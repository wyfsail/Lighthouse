import pandas as pd
from sklearn.model_selection import train_test_split
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.naive_bayes import MultinomialNB
from sklearn.metrics import accuracy_score, classification_report
import joblib

# 模型和向量化器文件路径
MODEL_FILE = 'trained_model.joblib'
VECTORIZER_FILE = 'tfidf_vectorizer.joblib'


def load_data(uid):
    """
    根据用户ID加载文章和评论数据。

    参数:
    - uid: 用户ID

    返回:
    - articles_df: 文章数据框
    - comments_df: 评论数据框
    """
    # 这里需要替换为实际的数据加载逻辑，比如从数据库或CSV文件中读取
    # 假设我们有一个函数 get_data_by_uid(uid) 可以获取对应的数据
    # articles_df, comments_df = get_data_by_uid(uid)

    # 示例：从CSV文件加载数据
    articles_file_path = 'data/articles.csv'
    comments_file_path = 'data/comments.csv'

    articles_df = pd.read_csv(articles_file_path, encoding='utf-8')
    comments_df = pd.read_csv(comments_file_path, encoding='utf-8')

    # 筛选出用户相关的文章和评论
    user_articles = articles_df[articles_df['user_id'] == uid]
    user_comments = comments_df[comments_df['user_id'] == uid]

    return user_articles, user_comments


def preprocess_data(articles_df, comments_df):
    """
    预处理数据，合并文章和评论内容。

    参数:
    - articles_df: 文章数据框
    - comments_df: 评论数据框

    返回:
    - combined_data: 合并后的数据框
    """
    if not comments_df.empty:
        comments_per_article = comments_df.groupby('page_id')['content'].apply(lambda x: ' '.join(x.dropna())).fillna(
            '')
        articles_df['combined_content'] = articles_df['content'] + ' ' + articles_df['id'].map(comments_per_article)
        articles_df['combined_content'].fillna(articles_df['content'], inplace=True)
    else:
        articles_df['combined_content'] = articles_df['content']

    return articles_df


def train_model(data_df):
    """
    训练并保存模型。

    参数:
    - data_df: 包含对话和标签的数据框

    返回:
    - model: 训练好的模型
    - vectorizer: TF-IDF 向量化器
    """
    X_train, X_test, y_train, y_test = train_test_split(data_df['combined_content'], data_df['是否遭遇霸凌'],
                                                        test_size=0.2, random_state=42)

    vectorizer = TfidfVectorizer(max_features=5000)
    X_train_vec = vectorizer.fit_transform(X_train)

    model = MultinomialNB()
    model.fit(X_train_vec, y_train)

    joblib.dump(model, MODEL_FILE)
    joblib.dump(vectorizer, VECTORIZER_FILE)

    return model, vectorizer