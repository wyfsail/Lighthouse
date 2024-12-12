# 使用 Python 3.8 作为基础镜像，这里使用更稳定的 slim 版本
FROM python:3.8.18-slim

# 设置环境变量，使用清华源作为加速源
ENV PYPI_MIRROR=https://pypi.tuna.tsinghua.edu.cn/simple

# 设置工作目录
WORKDIR /app

# 复制 requirements.txt 文件到工作目录
COPY requirements.txt .

# 安装依赖
RUN pip install --no-cache-dir -i $PYPI_MIRROR -r requirements.txt

# 复制应用程序代码到工作目录
COPY . /app

# 暴露 Flask 应用程序的默认端口 5000
EXPOSE 5000

ENV FLASK_RUN_PORT=5000
ENV FLASK_RUN_HOST=0.0.0.0
CMD ["flask", "run", "--port", "5000"]