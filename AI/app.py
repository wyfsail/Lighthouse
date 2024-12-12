from flask import Flask, request
from page.model import getPages
from user.model import analyze_user_profile
from bullying.model import get_result
app = Flask(__name__)

@app.route('/page',methods=['POST'])
def page():
    uid=request.get_json()['uid']
    result = getPages(uid)
    print(f"user_uid:{uid}")
    return result

@app.route('/predict', methods=['POST'])
def predict():
    uid = request.get_json()['uid']
    return get_result(uid)

@app.route('/user', methods=['POST'])
def user():
    uid=request.get_json()['uid']
    return analyze_user_profile(uid)


if __name__ == '__main__':
    # 运行Flask应用
    app.run(debug=True, host='0.0.0.0', port=5000)