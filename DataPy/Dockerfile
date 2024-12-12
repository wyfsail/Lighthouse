# 使用 Python 3.11 作为基础镜像
FROM python:3.11-slim

# 设置工作目录
WORKDIR /app

# 配置清华源加速 pip 安装
RUN pip config set global.index-url https://pypi.tuna.tsinghua.edu.cn/simple && \
    pip config set global.trusted-host pypi.tuna.tsinghua.edu.cn

# 将当前目录下的所有文件复制到容器的 /app 目录下
COPY . /app

# 安装 Python 依赖，假设你有一个 requirements.txt 文件
RUN pip install --no-cache-dir -r requirements.txt

# 运行 Python 应用程序
CMD ["python", "app.py"]