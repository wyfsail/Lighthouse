from flask import Flask, request, jsonify
import pandas as pd
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.naive_bayes import MultinomialNB
import joblib  # 用于保存和加载模型

app = Flask(__name__)

# 加载已保存的模型和TF-IDF向量化器
model = joblib.load('model.joblib')  # 假设你已将模型保存为model.joblib
vectorizer = joblib.load('vectorizer.joblib')  # 假设你已将TF-IDF向量化器保存为vectorizer.joblib


@app.route('/predict', methods=['POST'])
def predict():
    # 从请求中获取JSON数据
    data = request.get_json()

    # 提取对话文本
    dialog = data.get('dialog', '')

    # 使用TF-IDF向量化器将文本转换为特征向量
    X_new = vectorizer.transform([dialog])

    # 使用模型进行预测
    prediction = model.predict(X_new)[0]

    # 返回预测结果作为JSON响应
    return jsonify({'prediction': prediction})


if __name__ == '__main__':
    # 运行Flask应用
    app.run(debug=True, host='0.0.0.0', port=5000)