package cn.tecgui.cloud.pan.service;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileStatus;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@Service
public class HadoopService {

    @Value("${hadoop.fs.default.name}")
    private String defaultFS;

    /**
     * 将本地文件上传到HDFS。
     * @param srcPath 本地文件的路径。
     * @param destPath HDFS上的目标路径。
     * @throws Exception 如果上传过程中出现错误，则抛出异常。
     */
    public void uploadFile(String srcPath, String destPath) throws Exception {
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(URI.create(defaultFS), conf);
        Path src = new Path(srcPath);
        Path dest = new Path(destPath);
        fs.copyFromLocalFile(src, dest);
        fs.close();
    }

    /**
     * 下载指定路径的文件。
     * @param filePath 需要下载的文件的路径。
     * @return 返回一个输入流，用于读取文件内容。
     * @throws Exception 如果文件路径无效或者文件无法被打开，将抛出异常。
     */
    public InputStream downloadFile(String filePath) throws Exception {
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(URI.create(defaultFS), conf);
        Path path = new Path(filePath);
        return fs.open(path);
    }

    /**
     * 删除指定路径的文件。
     * @param filePath 需要删除的文件的路径。
     * @throws Exception 如果文件不存在或者无法删除，将抛出异常。
     */
    public void deleteFile(String filePath) throws Exception {
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(URI.create(defaultFS), conf);
        Path path = new Path(filePath);
        fs.delete(path, true);
        fs.close();
    }

    /**
     * 列出指定目录下的所有文件。
     * @param dirPath 需要列出文件的目录路径。
     * @return 返回一个包含所有文件名的列表。
     * @throws Exception 如果无法访问指定的目录或读取文件时发生错误，将抛出异常。
     */
    public List<String> listFiles(String dirPath) throws Exception {
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(URI.create(defaultFS), conf);
        Path path = new Path(dirPath);
        FileStatus[] fileStatuses = fs.listStatus(path);
        List<String> files = new ArrayList<>();
        for (FileStatus fileStatus : fileStatuses) {
            files.add(fileStatus.getPath().getName());
        }
        fs.close();
        return files;
    }
}
