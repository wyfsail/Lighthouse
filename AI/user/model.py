import pymysql
import pandas as pd
from flask import jsonify
from sklearn.feature_extraction.text import TfidfVectorizer

import os

# 创建数据库连接配置
db_config = {
    'host': os.environ.get('DB_HOST', 'localhost'),
    'port': int(os.environ.get('DB_PORT', 3306)),
    'user': os.environ.get('DB_USERNAME', 'bigdata_2024'),
    'password': os.environ.get('DB_PASSWORD', 'your_db_password'),
    'database': 'bigdata_2024',
    'charset': 'utf8mb4',
    'cursorclass': pymysql.cursors.DictCursor
}


def analyze_user_profile(user_uid):
    # 创建数据库连接
    connection = pymysql.connect(**db_config)
    result = {}

    try:
        # 获取文章数据
        pages_query = """SELECT id AS page_id, user_uid, title, content, create_time, common_num, thumbs_up_num, type, topic 
                         FROM app_pages WHERE user_uid = %s"""
        with connection.cursor() as cursor:
            cursor.execute(pages_query, (user_uid,))
            articles_data = cursor.fetchall()
        articles_df = pd.DataFrame(articles_data)

        # 获取评论数据
        comments_query = """SELECT id AS comment_id, create_time, page_id, content, 
                                    (SELECT COUNT(*) FROM app_comments AS c WHERE c.parent = app_comments.id) AS reply_num, 
                                    thumbs_up
                           FROM app_comments WHERE user_uid = %s"""
        with connection.cursor() as cursor:
            cursor.execute(comments_query, (user_uid,))
            comments_data = cursor.fetchall()
        comments_df = pd.DataFrame(comments_data)

        # 获取用户行为数据
        user_behavior_query = """SELECT page AS page_id, user_uid, total_time, is_common, is_thumbs_up 
                                 FROM app_user_page_method WHERE user_uid = %s"""
        with connection.cursor() as cursor:
            cursor.execute(user_behavior_query, (user_uid,))
            user_behavior_data = cursor.fetchall()
        user_behavior_df = pd.DataFrame(user_behavior_data)

        # 合并数据
        merged_df = pd.merge(articles_df, user_behavior_df, on='page_id', how='left')
        merged_df = pd.merge(merged_df, comments_df, on='page_id', how='left')

        # 选择正确的时间列，通常是 'create_time_x' 或 'create_time_y'
        if 'create_time_x' in merged_df.columns:
            merged_df['create_time'] = pd.to_datetime(merged_df['create_time_x'])
        elif 'create_time_y' in merged_df.columns:
            merged_df['create_time'] = pd.to_datetime(merged_df['create_time_y'])
        else:
            print("没有找到 'create_time' 列")
            return {}

        # 1. 分析用户的性格特点（简短的词语）
        # 活跃时间段
        merged_df['hour'] = merged_df['create_time'].dt.hour
        active_hours = merged_df.groupby('hour').size()
        most_active_hour = active_hours.idxmax()

        # 性格特点提取：活跃时间段分析
        if most_active_hour < 6:
            personality = "夜猫子"
        elif 6 <= most_active_hour < 12:
            personality = "晨型人"
        elif 12 <= most_active_hour < 18:
            personality = "白天活跃"
        else:
            personality = "傍晚活跃"

        # 2. 提取用户感兴趣的内容（直接从文章内容中提取关键词）
        # 使用 TF-IDF 从文章内容中提取关键词
        content_data = merged_df['content_x'].fillna('')  # 使用 content_x，因为这可能是合并后的内容列
        vectorizer = TfidfVectorizer(stop_words='english', max_features=5)  # 提取 5 个最重要的关键词
        X_content = vectorizer.fit_transform(content_data).toarray()
        feature_names = vectorizer.get_feature_names_out()

        # 将关键词转换为简短的词语表示
        interests_keywords = feature_names.tolist()

        # 3. 将结果存储到字典中
        result['personal'] = personality  # 性格特点
        result['keywords'] = interests_keywords  # 从文章内容中提取的兴趣关键词
    except Exception as ex:
        print(ex)
        result['personal'] = None  # 性格特点
        result['keywords'] = []  # 从文章内容中提取的兴趣关键词
    finally:
        connection.close()

    return jsonify(result)

# # 调用函数分析特定用户，并返回 JSON 结果
# user_uid = 1849713913726763008  # 传入你要分析的用户的uid
# result_json = analyze_user_profile(user_uid)
# print(result_json)
