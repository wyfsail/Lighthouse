from datetime import datetime
import random
import pymongo
import pandas as pd
import time

# MongoDB连接信息
import os

mongo_config = {
    'host': os.environ.get('MONGO_HOST', '127.0.0.1'),
    'port': 27017,
    'database': 'web',  # 数据库名
    'username': os.environ.get('MONGO_USERNAME', 'root'),  # 用户名
    'password': os.environ.get('MONGO_PASSWORD', 'your_mongo_password'),  # 密码
    'authenticationDatabase': 'admin',  # 验证数据库
    'connectTimeoutMS': 50000  # 超时时间（毫秒）
}

# 创建MongoDB连接
client = pymongo.MongoClient(
    host=mongo_config['host'],
    port=mongo_config['port'],
    username=mongo_config['username'],
    password=mongo_config['password'],
    authSource=mongo_config['authenticationDatabase'],
    connectTimeoutMS=mongo_config['connectTimeoutMS']
)

# 选择数据库和集合
db = client[mongo_config['database']]
collection = db['base_info']  # 原始数据集合
new_collection = db['cleaned_base_info']  # 处理后保存的数据集合
config_collection = db['config']  # 存储配置（例如上次插入时间戳的集合）

# 时间戳字段名称
timestamp_field = 'sendTime'


def get_last_insert_time():
    """ 获取上次插入的时间戳 """
    config_doc = config_collection.find_one({"_id": "last_insert_time"})
    if config_doc:
        return config_doc.get("timestamp", 0)
    return 0  # 如果没有找到，则返回0


def update_last_insert_time(new_timestamp):
    """ 更新最后插入的时间戳 """
    # 确保时间戳是普通的 Python int 类型
    new_timestamp = int(new_timestamp)

    # 更新 config 集合中的插入时间戳
    config_collection.update_one(
        {"_id": "last_insert_time"},
        {"$set": {"timestamp": new_timestamp}},
        upsert=True
    )


def process_and_store_data():
    # 获取上次插入的时间戳
    last_insert_time = get_last_insert_time()
    print(f"上次插入时间戳：{last_insert_time}")

    # 从集合中查询自上次插入时间之后的数据
    query = {timestamp_field: {"$gt": last_insert_time}}
    data = collection.find(query).sort(timestamp_field, pymongo.ASCENDING)  # 按时间戳升序排列数据

    # 使用 len(list(data)) 检查数据是否存在
    data_list = list(data)
    if len(data_list) == 0:
        print("集合中没有新的数据。")
        return

    # 将数据转换为DataFrame
    df = pd.DataFrame(data_list)

    # 如果没有数据
    if df.empty:
        print("集合中没有新的数据。")
        return

    # 筛选出可用于数据分析和可视化的字段
    columns_to_keep = [
        '_id', 'clientHeight', 'clientWidth', 'colorDepth', 'pixelDepth', 'deviceId',
        'screenWidth', 'screenHeight', 'vendor', 'platform', 'userUuid', 'sdkUserUuid',
        'appName', 'pageId', 'sessionId', 'sdkVersion', 'ip', 'sendTime'
    ]

    df_cleaned = df[columns_to_keep]

    # 处理空值：填充空值为0或空字符串，具体字段根据实际情况
    df_cleaned = df_cleaned.fillna({
        'clientHeight': 0,
        'clientWidth': 0,
        'colorDepth': 0,
        'pixelDepth': 0,
        'deviceId': '',
        'screenWidth': 0,
        'screenHeight': 0,
        'vendor': '',
        'platform': '',
        'userUuid': '',
        'sdkUserUuid': '',
        'appName': '',
        'pageId': '',
        'sessionId': '',
        'sdkVersion': '',
        'ip': '',
        'sendTime': 0
    })

    # 删除 appCode 列（如果存在）
    if 'appCode' in df_cleaned.columns:
        df_cleaned.drop(columns=['appCode'], inplace=True)

    # 删除 userUuid 和 ip 为空的行
    df_cleaned = df_cleaned[df_cleaned['userUuid'] != '']
    df_cleaned = df_cleaned[df_cleaned['ip'] != '']

    # 获取清理后数据的最大时间戳
    new_max_timestamp = df_cleaned[timestamp_field].max()
    print(f"当前数据的最大时间戳：{new_max_timestamp}")

    # 将清理后的数据保存到新的 MongoDB 集合
    new_data = df_cleaned.to_dict(orient='records')
    if new_data:
        new_collection.insert_many(new_data)
        print(f"已成功将 {len(new_data)} 条数据存入 MongoDB。")

        # 更新最后插入时间戳
        update_last_insert_time(new_max_timestamp)
    else:
        print("没有新的数据需要插入。")


def data_main():
    while True:
        process_and_store_data()
        time.sleep(86400)  # 每隔24小时查询一次新的数据并处理
