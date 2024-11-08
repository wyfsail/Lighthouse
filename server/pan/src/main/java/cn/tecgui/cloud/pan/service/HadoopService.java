package cn.tecgui.cloud.pan.service;

import cn.tecgui.cloud.pan.entity.HadoopFileDetail;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import org.apache.hadoop.fs.permission.FsPermission;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class HadoopService {

    @Value("${hadoop.fs.default.name}")
    private String defaultFS;

    private FileSystem fileSystem;

    /**
     * 初始化文件系统。
     * @throws IOException 如果无法获取文件系统，则抛出此异常。
     */
    @PostConstruct
    public void init() throws IOException {
        Configuration conf = new Configuration();
        fileSystem = FileSystem.get(URI.create(defaultFS), conf);
    }

    /**
     * 将本地文件上传到HDFS。
     * @param srcPath 本地文件的路径。
     * @param destPath HDFS上的目标路径。
     * @throws Exception 如果上传过程中出现错误，则抛出异常。
     */
    public void uploadFile(String srcPath, String destPath) throws Exception {
        Path src = new Path(srcPath);
        Path dest = new Path(destPath);
        fileSystem.copyFromLocalFile(src, dest);
    }

    /**
     * 下载指定路径的文件。
     * @param filePath 需要下载的文件的路径。
     * @return 返回一个输入流，用于读取文件内容。
     * @throws Exception 如果文件路径无效或者文件无法被打开，将抛出异常。
     */
    public InputStream downloadFile(String filePath) throws Exception {
        Path path = new Path(filePath);
        return fileSystem.open(path);
    }

    /**
     * 删除指定路径的文件。
     * @param filePath 需要删除的文件的路径。
     * @throws Exception 如果文件不存在或者无法删除，将抛出异常。
     */
    public void deleteFile(String filePath) throws Exception {
        Path path = new Path(filePath);
        fileSystem.delete(path, true);
    }

    /**
     * 创建文件。
     * @param path 需要创建的文件的路径。
     * @return 如果文件创建成功，返回true；否则抛出IOException异常。
     */
    public boolean createFile(String path) throws IOException {
        Path p = new Path(path);
        try (FSDataOutputStream outputStream = fileSystem.create(p)) {
            System.out.println(outputStream);
            return true;
        }
    }

    /**
     * 递归创建目录。
     * @param path 需要创建的目录的路径。
     * @return 如果目录创建成功，返回true；否则抛出IOException异常。
     * @throws IOException 如果发生输入/输出错误，则抛出此异常。
     */
    public boolean createDirectory(String path) throws IOException {
        Path p = new Path(path);
        if (fileSystem.exists(p)) {
            return true;
        }

        // 逐级创建目录
        String[] parts = path.split("/");
        StringBuilder currentPath = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty()) continue; // 跳过空部分
            currentPath.append("/").append(part);
            Path currentDir = new Path(currentPath.toString());
            if (!fileSystem.exists(currentDir)) {
                fileSystem.mkdirs(currentDir);
                setDirectoryPermissions(currentDir);
            }
        }
        return true;
    }


    /**
     * 修改指定路径的权限。
     * @param permissions 权限数组，包含路径和权限信息。
     * @throws IOException 如果发生I/O错误。
     */
    public void setPermissions(List<HadoopFileDetail> permissions) throws IOException {
        for (HadoopFileDetail detail : permissions) {
            Path path = new Path(detail.getFilePath());
            FsPermission permission = new FsPermission(detail.getPermission());
            fileSystem.setPermission(path, permission);
        }
    }

    /**
     * 设置目录的权限。
     * @param path 需要设置权限的目录路径。
     * @throws IOException 如果发生输入/输出错误，则抛出此异常。
     */
    private void setDirectoryPermissions(Path path) throws IOException {
        FsPermission permission = new FsPermission((short) 0755);
        fileSystem.setPermission(path, permission);
    }

    /**
     * 删除文件或目录。
     * @param paths 需要删除的文件或目录的路径列表。
     * @param recursive 是否递归删除，如果为true，则递归删除所有子目录和文件；如果为false，则只删除当前目录下的文件和空目录。
     * @return 返回删除失败的文件或目录的路径列表。
     * @throws IOException 当删除过程中发生IO错误时抛出此异常。
     */
    public List<String> deleteFilesOrDirectories(List<String> paths, boolean recursive) throws IOException {
        List<String> failedPaths = new ArrayList<>();
        for (String path : paths) {
            Path p = new Path(path);
            if (!fileSystem.delete(p, recursive)) {
                failedPaths.add(path);
            }
        }
        return failedPaths;
    }

    /**
     * 移动文件或目录。
     * @param srcPaths 源路径列表，每个元素代表一个待移动的文件或目录的路径。
     * @param destPaths 目标路径列表，每个元素代表对应源路径的目标位置。
     * @return 返回移动失败的源路径列表，如果所有文件或目录都成功移动，则返回空列表。
     * @throws IOException 如果发生I/O错误，例如源路径不存在，或者目标路径不可写等。
     */
    public List<String> moveFilesOrDirectories(List<String> srcPaths, List<String> destPaths) throws IOException {
        List<String> failedSrcPaths = new ArrayList<>();
        for (int i = 0; i < srcPaths.size(); i++) {
            Path src = new Path(srcPaths.get(i));
            Path dest = new Path(destPaths.get(i));
            if (!fileSystem.rename(src, dest)) {
                failedSrcPaths.add(srcPaths.get(i));
            }
        }
        return failedSrcPaths;
    }

    /**
     * 复制文件或目录。
     * @param srcPaths 源路径列表，包含需要被复制的文件或目录的路径。
     * @param destPaths 目标路径列表，包含复制后的文件或目录应存放的位置。
     * @return 返回一个列表，包含所有复制失败的源路径。如果所有文件或目录都成功复制，则返回空列表。
     * @throws IOException 当读取源文件或写入目标位置时发生错误，会抛出此异常。
     */
    public List<String> copyFilesOrDirectories(List<String> srcPaths, List<String> destPaths) throws IOException {
        List<String> failedSrcPaths = new ArrayList<>();
        for (int i = 0; i < srcPaths.size(); i++) {
            Path src = new Path(srcPaths.get(i));
            Path dest = new Path(destPaths.get(i));
            fileSystem.copyFromLocalFile(false, true, src, dest);
            if (!fileSystem.exists(dest)) {
                failedSrcPaths.add(srcPaths.get(i));
            }
        }
        return failedSrcPaths;
    }

    /**
     * 获取指定路径下的文件详细信息。
     * @param path 指定的路径。
     * @return 文件详细信息列表。
     * @throws IOException 如果发生I/O错误。
     */
    public List<HadoopFileDetail> getFileDetails(String path) throws IOException {
        Path p = new Path(path);
        FileStatus[] fileStatuses = fileSystem.listStatus(p);

        List<HadoopFileDetail> fileDetails = new ArrayList<>();
        for (FileStatus fileStatus : fileStatuses) {
            String relativePath = fileStatus.getPath().toString().replace(defaultFS, "");
            HadoopFileDetail detail = new HadoopFileDetail(
                    fileStatus.getPath().getName(),  // 文件名
                    relativePath, // 文件路径
                    formatSize(fileStatus.getLen()), // 文件大小
                    getFileType(fileStatus),         // 文件类型
                    formatTimestamp(fileStatus.getModificationTime()), // 更新时间
                    fileStatus.getPermission().toString() // 权限信息
            );
            fileDetails.add(detail);
        }

        return fileDetails;
    }

    /**
     * 将字节大小格式化为可读的字符串。
     * @param size 需要格式化的字节大小。
     * @return 如果size小于等于0，返回"0 B"；否则返回格式化后的字符串，例如"1.23 MB"。
     */
    private String formatSize(long size) {
        if (size <= 0) return "0 B";
        final String[] units = new String[] { "B", "KB", "MB", "GB", "TB" };
        int digitGroups = (int) (Math.log10(size) / Math.log10(1024));
        return new DecimalFormat("#,##0.#").format(size / Math.pow(1024, digitGroups)) + " " + units[digitGroups];
    }

    /**
     * 读取指定路径文件的内容。
     * @param path 需要读取的文件的路径。
     * @return 返回文件内容的字符串形式。
     * @throws IOException 如果读取过程中发生IO错误，则抛出此异常。
     */
    public String readFileContent(String path) throws IOException {
        Path p = new Path(path);
        try (FSDataInputStream inputStream = fileSystem.open(p)) {
            byte[] buffer = new byte[(int) fileSystem.getFileStatus(p).getLen()];
            inputStream.readFully(buffer);
            return new String(buffer, StandardCharsets.UTF_8);
        }
    }

    /**
     * 将指定内容写入到指定路径的文件中。
     * @param path 需要写入的文件的路径。
     * @param content 需要写入的内容。
     * @throws IOException 如果发生输入/输出错误，则抛出此异常。
     */
    public void writeFileContent(String path, String content) throws IOException {
        Path p = new Path(path);
        try (FSDataOutputStream outputStream = fileSystem.create(p, true)) {
            outputStream.write(content.getBytes(StandardCharsets.UTF_8));
        }
    }

    /**
     * 获取文件类型。
     * @param fileStatus 需要判断类型的文件状态。
     * @return 如果文件状态是目录，返回"Directory"；否则返回"File"。
     */
    private String getFileType(FileStatus fileStatus) {
        return fileStatus.isDirectory() ? "Directory" : "File";
    }

    /**
     * 将时间戳格式化为"yyyy-MM-dd HH:mm:ss"格式的字符串。
     * @param timestamp 需要格式化的时间戳。
     * @return 返回格式化后的时间字符串。
     */
    private String formatTimestamp(long timestamp) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(timestamp));
    }

    /**
     * 检查指定路径的文件是否存在。
     * @param filePath 需要检查的文件路径。
     * @return 如果文件存在，返回true；否则返回false。
     * @throws IOException 当发生输入输出异常时抛出。
     */
    public boolean fileExists(String filePath) throws IOException {
        Path path = new Path(filePath);
        return fileSystem.exists(path);
    }

    /**
     * 检查指定路径的文件是否为空。
     * @param filePath 需要检查的文件的路径。
     * @return 如果文件为空，返回true；否则返回false。
     * @throws IOException 当读取文件状态时发生错误，抛出此异常。
     */
    public boolean isFileEmpty(String filePath) throws IOException {
        Path path = new Path(filePath);
        FileStatus fileStatus = fileSystem.getFileStatus(path);
        return fileStatus.getLen() == 0;
    }

    /**
     * 获取指定路径文件的大小。
     * @param path 需要获取大小的文件的路径。
     * @return 返回文件的大小，单位为字节。
     * @throws IOException 如果读取文件状态时发生错误，将抛出此异常。
     */
    public long getFileSize(String path) throws IOException {
        FileStatus fileStatus = fileSystem.getFileStatus(new Path(path));
        return fileStatus.getLen();
    }
}