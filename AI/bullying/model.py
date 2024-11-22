import pandas as pd
from sklearn.model_selection import train_test_split
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.naive_bayes import MultinomialNB
from sklearn.metrics import accuracy_score, classification_report
import joblib

# 加载CSV 文件的路径
file_path = 'data/bully.csv'
data = pd.read_csv(file_path, encoding='utf8')

# 分割数据为训练集和测试集
X_train, X_test, y_train, y_test = train_test_split(data['对话'], data['是否遭遇霸凌'], test_size=0.2, random_state=42)

# 使用TF-IDF向量化器将文本数据转换为数值特征
vectorizer = TfidfVectorizer(max_features=5000)
X_train_vec = vectorizer.fit_transform(X_train)
X_test_vec = vectorizer.transform(X_test)

# 使用多项式朴素贝叶斯模型进行训练
model = MultinomialNB()
model.fit(X_train_vec, y_train)

# 保存训练好的模型
joblib_file = 'trained_model.joblib'  # 指定保存模型的文件名
joblib.dump(model, joblib_file)
print(f"Model saved to {joblib_file}")
# 在测试集上进行预测
y_pred = model.predict(X_test_vec)

# 创建一个包含原始测试集和预测结果的 DataFrame
test_with_predictions = X_test.to_frame()
test_with_predictions['是否遭遇霸凌'] = y_test
test_with_predictions['预测结果'] = y_pred

# 打印合并后的数据集
print(test_with_predictions[['对话', '是否遭遇霸凌', '预测结果']])

# 计算并输出准确率
accuracy = accuracy_score(y_test, y_pred)
print(f"Accuracy: {accuracy * 100:.2f}%")

# 输出更详细的分类报告
print(classification_report(y_test, y_pred))
file_path2 = 'data/test.csv'
test_data = pd.read_csv(file_path, encoding='gbk')



# 加载CSV 文件的路径
file_path = 'data/bully.csv'
data = pd.read_csv(file_path, encoding='gbk')

# 分割数据为训练集和测试集
X_train, X_test, y_train, y_test = train_test_split(data['对话'], data['是否遭遇霸凌'], test_size=0.2, random_state=42)

# 使用TF-IDF向量化器将文本数据转换为数值特征
vectorizer = TfidfVectorizer(max_features=5000)
X_train_vec = vectorizer.fit_transform(X_train)
X_test_vec = vectorizer.transform(X_test)

# 使用多项式朴素贝叶斯模型进行训练
model = MultinomialNB()
model.fit(X_train_vec, y_train)

# 在测试集上进行预测
y_pred = model.predict(X_test_vec)

# 创建一个包含原始测试集和预测结果的 DataFrame
test_with_predictions = X_test.to_frame()
test_with_predictions['是否遭遇霸凌'] = y_test
test_with_predictions['预测结果'] = y_pred

# 打印合并后的数据集
print(test_with_predictions[['对话', '是否遭遇霸凌', '预测结果']])

# 计算并输出准确率
accuracy = accuracy_score(y_test, y_pred)
print(f"Accuracy: {accuracy * 100:.2f}%")

# 输出更详细的分类报告
print(classification_report(y_test, y_pred))

# 加载测试数据的路径
file_path3 = 'data/test.csv'
test_data1 = pd.read_csv(file_path3, encoding='gbk')

# 使用训练好的模型预测 test_data
X_test2 = vectorizer.transform(test_data1['对话'])  # 直接使用向量化器进行转换
y_pred2 = model.predict(X_test2)

# 创建一个包含原始测试集和预测结果的 DataFrame
test_with_predictions2 = test_data1.copy()
test_with_predictions2['预测结果'] = y_pred2

# 打印合并后的数据集
print(test_with_predictions2[['对话', '预测结果']])

# 计算并输出准确率
accuracy2 = accuracy_score(test_data1['是否遭遇霸凌'], y_pred2)
print(f"Accuracy on test_data: {accuracy2 * 100:.2f}%")

# 输出更详细的分类报告
print(classification_report(test_data1['是否遭遇霸凌'], y_pred2))