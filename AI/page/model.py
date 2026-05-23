import pandas as pd
from flask import jsonify
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.metrics.pairwise import cosine_similarity
import pymysql
import random


import os

def getPages(user):
    # 数据库连接信息
    db_config = {
        'host': os.environ.get('DB_HOST', 'localhost'),
        'port': int(os.environ.get('DB_PORT', 3306)),
        'user': os.environ.get('DB_USERNAME', 'bigdata_2024'),
        'password': os.environ.get('DB_PASSWORD', 'your_db_password'),
        'database': 'bigdata_2024',
        'charset': 'utf8mb4',
        'cursorclass': pymysql.cursors.DictCursor
    }

    # 创建数据库连接
    connection = pymysql.connect(**db_config)

    print(connection)
    # 从数据库中请求文章数据
    pages_query = """select id,user_uid,title,content,create_time,common_num,thumbs_up_num,
  type as type,
  topic as topic from app_pages;"""
    with connection.cursor() as cursor:
        cursor.execute(pages_query)
        articles_data = cursor.fetchall()
    articles_df = pd.DataFrame(articles_data)

    # 从数据库中请求评论数据
    comments_query = """
  SELECT id, create_time, page_id, content, (select count(*) from app_comments as c where c.parent = app_comments.id ) as reply_num, thumbs_up
  FROM app_comments;
  """
    with connection.cursor() as cursor:
        cursor.execute(comments_query)
        comments_data = cursor.fetchall()
    comments_df = pd.DataFrame(comments_data)

    # 从数据库中请求用户行为数据
    user_behavior_query = """select page as page_id,user_uid,total_time,is_common,is_thumbs_up from app_user_page_method"""
    with connection.cursor() as cursor:
        cursor.execute(user_behavior_query)
        user_behavior_data = cursor.fetchall()
    user_behavior_df = pd.DataFrame(user_behavior_data)

    # 合并文章和评论内容
    comments_per_page = comments_df.groupby('page_id')['content'].apply(lambda x: ' '.join(x.dropna())).fillna('')
    articles_df['combined_content'] = articles_df['content'] + ' ' + articles_df['id'].map(comments_per_page)
    articles_df['combined_content'].fillna(articles_df['content'], inplace=True)

    # 确保所有用户行为记录中的 page_id 存在于 articles_df 中
    valid_article_ids = set(articles_df['id'])
    user_behavior_df = user_behavior_df[user_behavior_df['page_id'].isin(valid_article_ids)]

    # 提取用户最近查看的文章ID
    user_id = user  # 假设用户ID为1
    user_behavior_df = user_behavior_df[user_behavior_df['user_uid'] == user_id]

    if user_behavior_df.empty:
        print("用户行为数据为空，将随机推荐文章。")

    if articles_df.empty:
        print("文章数据为空，无法生成推荐。")

    # 使用TF-IDF提取文章特征
    tfidf = TfidfVectorizer(stop_words=None)
    tfidf_matrix = tfidf.fit_transform(articles_df['combined_content'])

    # 计算文章之间的相似度矩阵
    cosine_sim = cosine_similarity(tfidf_matrix, tfidf_matrix)

    # 用户行为加权
    def user_behavior_weight(user_id, articles_df, user_behavior_df):
        recent_articles = user_behavior_df[user_behavior_df['user_uid'] == user_id]
        weights = {}

        for _, row in recent_articles.iterrows():
            article_id = row['page_id']
            view_time = row['total_time']
            is_like = row['is_thumbs_up']
            is_comment = row['is_common']

            # 计算权重
            weight = view_time * (1 + int(is_like) + int(is_comment))
            weights[article_id] = weight

        return weights

    weights = user_behavior_weight(user_id, articles_df, user_behavior_df)
    if not weights:
        print("用户行为权重为空，将随机推荐文章。")

    # 生成推荐
    def get_recommendations(user_id, articles_df, cosine_sim, weights, min_n=3, max_n=5):
        if not weights:
            # 随机推荐文章
            all_articles = articles_df.sample(frac=1).reset_index(drop=True)
            num_recommendations = random.randint(min_n, max_n)
            recommended_articles = all_articles.head(num_recommendations)
        else:
            # 获取用户最近查看的文章ID
            recent_article_ids = list(weights.keys())

            # 计算每篇文章的加权相似度得分
            sim_scores = []
            for article_id in recent_article_ids:
                idx = articles_df[articles_df['id'] == article_id].index[0]  # 使用 'id' 列
                sim_scores.extend([(i, cosine_sim[idx][i] * weights[article_id]) for i in range(len(articles_df))])

            # 排序并去重
            sim_scores = sorted(sim_scores, key=lambda x: x[1], reverse=True)
            sim_scores = [(i, score) for i, score in sim_scores if i not in recent_article_ids]

            # 获取推荐文章ID
            recommended_article_indices = [i[0] for i in sim_scores]
            recommended_articles = articles_df.iloc[recommended_article_indices]

            # 去除重复的文章
            recommended_articles = recommended_articles.drop_duplicates(subset=['id'])

            # 控制推荐文章数量
            num_recommendations = min(max_n, max(min_n, len(recommended_articles)))
            recommended_articles = recommended_articles.head(num_recommendations)

        return recommended_articles

    # 获取推荐文章
    recommended_articles = get_recommendations(user_id, articles_df, cosine_sim, weights, min_n=3, max_n=5)
    print("推荐文章:")
    print(recommended_articles[['id', 'title']])
    ids = recommended_articles['id'].tolist()
    titles = recommended_articles['title'].tolist()
    # 关闭数据库连接
    connection.close()
    return jsonify({'ids': ids, 'titles': titles})
