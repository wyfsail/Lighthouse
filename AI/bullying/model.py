import pymysql
import pandas as pd
from flask import jsonify
from sklearn.model_selection import train_test_split
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.naive_bayes import MultinomialNB
from sklearn.metrics import accuracy_score
import joblib
import warnings

# 无视警告
warnings.filterwarnings("ignore")

import os

# 数据库配置（根据实际情况修改）
db_config = {
    'host': os.environ.get('DB_HOST', 'localhost'),
    'port': int(os.environ.get('DB_PORT', 3306)),
    'user': os.environ.get('DB_USERNAME', 'bigdata_2024'),
    'password': os.environ.get('DB_PASSWORD', 'your_db_password'),
    'database': 'bigdata_2024',
    'charset': 'utf8mb4',
    'cursorclass': pymysql.cursors.DictCursor
}

# 模型和向量化器文件路径
MODEL_FILE = 'trained_model.joblib'
VECTORIZER_FILE = 'tfidf_vectorizer.joblib'


def load_data(uid):
    connection = pymysql.connect(**db_config)
    try:
        # 获取文章数据
        pages_query = """SELECT id AS page_id, user_uid, title, content, create_time, common_num, thumbs_up_num, type, topic 
                                FROM app_pages WHERE user_uid = %s"""
        with connection.cursor() as cursor:
            cursor.execute(pages_query, (uid,))
            articles_data = cursor.fetchall()
        articles_df = pd.DataFrame(articles_data)

        # 获取评论数据
        comments_query = """SELECT id AS comment_id, create_time, page_id, content, 
                                           (SELECT COUNT(*) FROM app_comments AS c WHERE c.parent = app_comments.id) AS reply_num, 
                                           thumbs_up
                                  FROM app_comments WHERE user_uid = %s or for_user= %s"""
        with connection.cursor() as cursor:
            cursor.execute(comments_query, (uid, uid,))
            comments_data = cursor.fetchall()
        comments_df = pd.DataFrame(comments_data)

    finally:
        connection.close()

    return articles_df, comments_df


def preprocess_data(articles_df, comments_df):
    # 将评论按文章合并
    if not comments_df.empty:
        comments_per_article = comments_df.groupby('page_id')['content'].apply(lambda x: ' '.join(x.dropna())).fillna(
            '')
        articles_df['combined_content'] = articles_df['content'] + ' ' + articles_df['page_id'].map(
            comments_per_article)
        articles_df['combined_content'].fillna(articles_df['content'], inplace=True)
    else:
        articles_df['combined_content'] = articles_df['content']

    # 这里可以添加更多的特征工程，比如统计用户的评论情感，互动数等
    articles_df['total_interactions'] = articles_df['common_num'] + articles_df['thumbs_up_num']  # 总互动数
    articles_df['is_positive'] = articles_df['total_interactions'] > 10  # 假设如果互动数大于10视为积极互动

    return articles_df


def train_model(data_df):
    # 假设标签列 'label' 是我们需要预测的目标列，目标是预测用户是否遭遇霸凌
    # 这里假设通过用户的互动情况等判断是否遭遇霸凌
    data_df['label'] = data_df['is_positive']  # 这里简单假设，实际中需要根据真实标签数据来设定

    # 数据集划分
    X_train, X_test, y_train, y_test = train_test_split(data_df[['combined_content', 'total_interactions']],
                                                        data_df['label'],
                                                        test_size=0.2, random_state=42)

    # TF-IDF 向量化
    vectorizer = TfidfVectorizer(max_features=5000)
    X_train_vec = vectorizer.fit_transform(X_train['combined_content'])

    # 训练模型
    model = MultinomialNB()
    model.fit(X_train_vec, y_train)

    # 模型评估
    X_test_vec = vectorizer.transform(X_test['combined_content'])
    y_pred = model.predict(X_test_vec)

    # 输出准确率
    accuracy = accuracy_score(y_test, y_pred)
    print(f"Accuracy: {accuracy}")

    # 保存模型和向量化器
    joblib.dump(model, MODEL_FILE)
    joblib.dump(vectorizer, VECTORIZER_FILE)

    return model, vectorizer


def predict_bullying(model, vectorizer, articles_df):
    # 使用 TF-IDF 向量化器转换文章内容
    X = vectorizer.transform(articles_df['combined_content'])

    # 预测结果
    predictions = model.predict(X)

    # 将预测结果转换为 JSON 格式
    result = {
        'uid': str(articles_df['user_uid'].iloc[0]),
        'bullyingPredicted': True if predictions.mean() == 1 else False
    }

    return result


# 示例：训练模型
def get_result(uid):
    # 加载数据
    articles_df, comments_df = load_data(uid)

    # 预处理数据
    combined_df = preprocess_data(articles_df, comments_df)

    # 训练模型
    model, vectorizer = train_model(combined_df)

    # 获取预测结果
    result= predict_bullying(model, vectorizer, articles_df)
    print(result)

    return jsonify(result)
