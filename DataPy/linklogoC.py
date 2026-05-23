import pymongo
import pandas as pd
from datetime import datetime
import traceback

import os

# MongoDB 连接信息
mongo_config = {
    'host': os.environ.get('MONGO_HOST', '127.0.0.1'),
    'port': 27017,
    'database': 'web',
    'username': os.environ.get('MONGO_USERNAME', 'root'),
    'password': os.environ.get('MONGO_PASSWORD', 'your_mongo_password'),
    'authenticationDatabase': 'admin',
    'connectTimeoutMS': 50000
}

client = pymongo.MongoClient(
    host=mongo_config['host'],
    port=mongo_config['port'],
    username=mongo_config['username'],
    password=mongo_config['password'],
    authSource=mongo_config['authenticationDatabase'],
    connectTimeoutMS=mongo_config['connectTimeoutMS']
)

db = client[mongo_config['database']]
collection = db['linkedhashmap']
user_tags_collection = db['user_tags']

# 定义时间段和称号的映射
time_periods = [
    (range(0, 6), "熬夜小先锋", "早点休息，身体才是本钱哦！"),
    (range(6, 9), "早起的小鸟", "一日之计在于晨，加油！"),
    (range(9, 12), "办公小能手", "工作时间效率满满！"),
    (range(12, 14), "午休小憩者", "适当休息，补充能量！"),
    (range(14, 18), "下午冲刺者", "下午也要保持状态，加油！"),
    (range(18, 21), "晚间学习达人", "努力的人最闪亮！"),
    (range(21, 24), "夜猫子", "注意劳逸结合哦！")
]

# 根据小时获取称号和提示
def get_time_title(hour):
    for period, title, tip in time_periods:
        if hour in period:
            return title, tip
    return "未知时间段", "保持好状态，继续加油！"


# 数据清洗函数
def process_data(df):
    print("原始数据的列名：", df.columns)

    # 删除不需要的列
    columns_to_drop = ['trans', 'dom', 'res', 'errMessage', 'errStack',
                       'requestMethod', 'action', 'appcache']
    df_cleaned = df.drop(columns=columns_to_drop, errors='ignore')

    # 填充空值
    df_cleaned = df_cleaned.fillna({
        'triggerTime': 0,
        'duration': 0,
        'requestUrl': '',
        'transferSize': 0,
        'encodedBodySize': 0,
        'decodedBodySize': 0
    })

    return df_cleaned


# 用户标签生成函数
def generate_user_tags(df):
    # 可用的分组字段候选列表
    potential_keys = ['initiator', 'requestUrl', 'triggerPageUrl']
    available_keys = [key for key in potential_keys if key in df.columns]

    if not available_keys:
        raise KeyError("找不到用于分组的字段，请检查数据")

    grouping_key = available_keys[0]
    print(f"使用字段 '{grouping_key}' 进行分组")

    user_tags = {}
    grouped = df.groupby(grouping_key)

    for user, group in grouped:
        tags = {}

        # 活跃时间段与称号
        if 'triggerTime' in group:
            group['triggerTime'] = pd.to_datetime(group['triggerTime'], unit='ms', errors='coerce')
            group = group.dropna(subset=['triggerTime'])
            if not group.empty:
                active_hours = group['triggerTime'].dt.hour.value_counts().idxmax()
                title, tip = get_time_title(active_hours)
                tags['活跃时间段'] = f"{active_hours}点"
                tags['称号'] = title
                tags['提示'] = tip

        # 页面加载性能
        if 'duration' in group and not group['duration'].isnull().all():
            avg_duration = group['duration'].mean()
            tags['平均加载时间'] = f"{avg_duration:.2f} ms"

        # 访问最多的页面
        if 'requestUrl' in group and not group['requestUrl'].isnull().all():
            top_url = group['requestUrl'].value_counts().idxmax()
            tags['访问最多页面'] = top_url

        user_tags[user] = tags

    return user_tags


# 数据分析与标签生成主函数
def analyze_and_generate_tags():
    try:
        # 从 MongoDB 获取数据
        data_cursor = collection.find({}, {'_id': 0})
        data_list = list(data_cursor)

        if data_list:
            # 转换为 DataFrame
            df = pd.DataFrame(data_list)
            print("原始数据已加载")

            # 数据清洗
            df_cleaned = process_data(df)
            print("数据清洗完成")

            # 生成用户标签
            user_tags = generate_user_tags(df_cleaned)
            print("用户标签生成完成")

            # 存储用户标签到 MongoDB
            for user, tags in user_tags.items():
                print(f"存储用户 {user} 的标签: {tags}")
                user_tags_collection.update_one(
                    {'user': user},
                    {'$set': {'tags': tags, 'updated_at': datetime.now()}},
                    upsert=True
                )
            print("用户标签已存储到 MongoDB")
        else:
            print("没有新的数据可供分析")

    except Exception as e:
        print(f"数据分析和标签生成时发生错误: {e}")
        traceback.print_exc()
