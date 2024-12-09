package cn.tecgui.cloud.pan.service;

import cn.tecgui.cloud.pan.entity.HadoopFileDetail;
import cn.tecgui.cloud.pan.entity.vo.FileDetailVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import org.apache.hadoop.fs.permission.FsPermission;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
@Slf4j
public class HadoopService {

    @Value("${hadoop.fs.default.name}")
    private String defaultFS;

    private FileSystem fileSystem;

    /**
     * 初始化文件系统。
     *
     * @throws IOException 如果无法获取文件系统，则抛出此异常。
     */
    @PostConstruct
    public void init() throws IOException {
        Configuration conf = new Configuration();
        fileSystem = FileSystem.get(URI.create(defaultFS), conf);
    }

    /**
     * 将本地文件或文件夹上传到HDFS。
     *
     * @param file         需要上传的文件。
     * @param relativePath 文件的相对路径。
     * @throws Exception 如果上传过程中出现错误，则抛出异常。
     */
    public void uploadFile(MultipartFile file, String relativePath) throws Exception {
        // 获取文件名
        String fileName = file.getOriginalFilename();
        if (fileName == null) {
            throw new IllegalArgumentException("文件名不能为空");
        }
        Path hdfsFilePath = new Path(relativePath, fileName);
        // 确保目标路径的父目录存在
        Path parentDir = hdfsFilePath.getParent();
        if (parentDir != null && !fileSystem.exists(parentDir)) {
            fileSystem.mkdirs(parentDir);
        }
        // 上传文件
        try (InputStream inputStream = file.getInputStream();
             FSDataOutputStream outputStream = fileSystem.create(hdfsFilePath)) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        } catch (IOException e) {
            throw new Exception("文件上传失败: " + e.getMessage(), e);
        }

        System.out.println("文件已成功上传到：" + hdfsFilePath.toString());
    }

    /**
     * 下载指定路径的文件。
     *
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
     *
     * @param filePath 需要删除的文件的路径。
     * @throws Exception 如果文件不存在或者无法删除，将抛出异常。
     */
    public void deleteFile(String filePath) throws Exception {
        Path path = new Path(filePath);
        fileSystem.delete(path, true);
    }

    /**
     * 创建文件。
     *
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
     *
     * @param path 需要创建的目录的路径。
     * @return 如果目录创建成功，返回true；否则抛出IOException异常。
     * @throws IOException 如果发生输入/输出错误，则抛出此异常。
     */
    public boolean createDirectory(String path) throws IOException {
        Path p = new Path(path);
        if (fileSystem.exists(p)) {
            return true;
        }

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
     *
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
     *
     * @param path 需要设置权限的目录路径。
     * @throws IOException 如果发生输入/输出错误，则抛出此异常。
     */
    private void setDirectoryPermissions(Path path) throws IOException {
        FsPermission permission = new FsPermission((short) 0755);
        fileSystem.setPermission(path, permission);
    }

    /**
     * 删除文件或目录。
     *
     * @param paths     需要删除的文件或目录的路径列表。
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
     * 检测文件是否存在，并返回文件详细信息。
     *
     * @param srcPaths  源路径列表，每个元素代表一个待移动的文件或目录的路径。
     * @param destPaths 目标路径列表，每个元素代表对应源路径的目标位置。
     * @return 返回一个包含文件详细信息的 Map。
     * @throws IOException 如果发生I/O错误。
     */
    public Map<String, Object> checkAndReturnFileDetails(List<String> srcPaths, List<String> destPaths) throws IOException {
        List<FileDetailVO> existingFiles = new ArrayList<>();
        List<FileDetailVO> nonExistingFiles = new ArrayList<>();

        for (int i = 0; i < srcPaths.size(); i++) {
            Path src = new Path(srcPaths.get(i));
            Path dest = new Path(destPaths.get(i));

            if (fileSystem.exists(dest)) {
                FileStatus fileStatus = fileSystem.getFileStatus(dest);
                String relativePath = fileStatus.getPath().toString().replace(defaultFS, "");
                FileDetailVO fileDetail = new FileDetailVO(
                        fileStatus.getPath().getName(),  // 文件名
                        relativePath, // 文件路径
                        formatSize(fileStatus.getLen()), // 文件大小
                        getFileType(fileStatus),         // 文件类型
                        formatTimestamp(fileStatus.getModificationTime()), // 更新时间
                        fileStatus.getPermission().toString() // 权限信息
                );
                existingFiles.add(fileDetail);
            } else {
                nonExistingFiles.add(new FileDetailVO(
                        src.getName(),
                        src.toString(),
                        "-", // 文件大小未知
                        "-", // 文件类型未知
                        "-", // 修改时间未知
                        "-" // 权限未知
                ));
                // 如果文件不重复，直接移动
                if (!fileSystem.rename(src, dest)) {
                    throw new IOException("Failed to move file from " + src + " to " + dest);
                }
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("existingFiles", existingFiles);
        result.put("nonExistingFiles", nonExistingFiles);
        return result;
    }


    /**
     * 移动文件或目录。
     *
     * @param srcPaths  源路径列表。
     * @param destPaths 目标路径列表。
     * @param actions   对每个源路径对应的操作，包括"overwrite"（覆盖）、"skip"（跳过）和"cancel"（取消）。
     * @return 返回一个包含两个键值对的Map，其中"failedSrcPaths"键对应一个列表，该列表包含了所有移动失败的源路径；"duplicateFiles"键对应一个列表，该列表包含了所有重复文件的信息，每个信息是一个Map，包含"src"和"dest"两个键，分别对应源路径和目标路径。
     * @throws IOException 如果发生I/O错误。
     */
    public Map<String, Object> moveFilesOrDirectories(List<String> srcPaths, List<String> destPaths, List<String> actions) throws IOException {
        List<String> failedSrcPaths = new ArrayList<>();
        List<Map<String, String>> duplicateFiles = new ArrayList<>();

        for (int i = 0; i < srcPaths.size(); i++) {
            Path src = new Path(srcPaths.get(i));
            Path dest = new Path(destPaths.get(i));
            String action = actions.get(i);
            if (fileSystem.exists(dest)) {
                Map<String, String> duplicateInfo = new HashMap<>();
                duplicateInfo.put("src", src.toString());
                duplicateInfo.put("dest", dest.toString());

                switch (action) {
                    case "overwrite":
                        fileSystem.delete(dest, true);
                        if (!fileSystem.rename(src, dest)) {
                            failedSrcPaths.add(srcPaths.get(i));
                        }
                        break;
                    case "skip":
                        System.out.println("Target path already exists, skipping: " + dest);
                        duplicateFiles.add(duplicateInfo);
                        break;
                    case "cancel":
                        System.out.println("Target path already exists, canceling: " + dest);
                        failedSrcPaths.add(srcPaths.get(i));
                        duplicateFiles.add(duplicateInfo);
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid action: " + action);
                }
            } else {
                if (!fileSystem.rename(src, dest)) {
                    failedSrcPaths.add(srcPaths.get(i));
                }
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("failedSrcPaths", failedSrcPaths);
        result.put("duplicateFiles", duplicateFiles);
        return result;
    }

    /**
     * 复制文件或目录。
     *
     * @param srcPaths  源路径列表，包含需要被复制的文件或目录的路径。
     * @param destPaths 目标路径列表，包含复制后的文件或目录应存放的位置。
     * @return 返回一个列表，包含所有复制失败的源路径。如果所有文件或目录都成功复制，则返回空列表。
     * @throws IOException 当读取源文件或写入目标位置时发生错误，会抛出此异常。
     */
    public List<String> copyFilesOrDirectories(List<String> srcPaths, List<String> destPaths) throws IOException {
        List<String> failedSrcPaths = new ArrayList<>();
        for (int i = 0; i < srcPaths.size(); i++) {
            Path src = new Path(srcPaths.get(i));
            Path dest = new Path(destPaths.get(i));

            // 打印源路径和目标路径
            log.info("Processing source path: {}, destination path: {}", src, dest);

            // 检查源路径和目标路径是否相同
            if (src.equals(dest)) {
                log.warn("Source and destination paths are the same: {}. Skipping copy operation.", src);
                continue;
            }

            // 检查源文件是否存在
            if (!fileSystem.exists(src)) {
                log.error("Source file does not exist: {}", src);
                failedSrcPaths.add(srcPaths.get(i));
                continue;
            }

            // 记录源文件的状态
            FileStatus srcFileStatus = fileSystem.getFileStatus(src);
            log.info("Source file status: name={}, path={}, size={}, modificationTime={}",
                    srcFileStatus.getPath().getName(),
                    srcFileStatus.getPath(),
                    srcFileStatus.getLen(),
                    srcFileStatus.getModificationTime());

            // 检查目标路径是否已存在，如果存在则创建副本
            if (fileSystem.exists(dest)) {
                String baseName = dest.getName();
                String parentPath = dest.getParent().toString();
                int index = 1;
                while (true) {
                    String newFileName = baseName + " (" + index + ")";
                    Path newDest = new Path(parentPath, newFileName);
                    if (!fileSystem.exists(newDest)) {
                        dest = newDest;
                        break;
                    }
                    index++;
                }
            }

            // 执行复制操作
            try {
                fileSystem.copyFromLocalFile(false, true, src, dest);
                if (!fileSystem.exists(dest)) {
                    log.error("Failed to copy file from {} to {}", src, dest);
                    failedSrcPaths.add(srcPaths.get(i));
                } else {
                    log.info("Successfully copied file from {} to {}", src, dest);

                    // 记录目标文件的状态
                    FileStatus destFileStatus = fileSystem.getFileStatus(dest);
                    log.info("Destination file status: name={}, path={}, size={}, modificationTime={}",
                            destFileStatus.getPath().getName(),
                            destFileStatus.getPath(),
                            destFileStatus.getLen(),
                            destFileStatus.getModificationTime());
                }
            } catch (IOException e) {
                log.error("Error copying file from {} to {}: {}", src, dest, e.getMessage());
                failedSrcPaths.add(srcPaths.get(i));
            }

            // 再次检查源文件是否存在
            if (!fileSystem.exists(src)) {
                log.error("Source file is missing after copy operation: {}", src);
                failedSrcPaths.add(srcPaths.get(i));
            }
        }
        return failedSrcPaths;
    }

    /**
     * 获取指定路径下的文件详细信息。
     *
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
     *
     * @param size 需要格式化的字节大小。
     * @return 如果size小于等于0，返回"0 B"；否则返回格式化后的字符串，例如"1.23 MB"。
     */
    private String formatSize(long size) {
        if (size <= 0) return "0 B";
        final String[] units = new String[]{"B", "KB", "MB", "GB", "TB"};
        int digitGroups = (int) (Math.log10(size) / Math.log10(1024));
        return new DecimalFormat("#,##0.#").format(size / Math.pow(1024, digitGroups)) + " " + units[digitGroups];
    }

    /**
     * 读取指定路径文件的内容。
     *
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
     *
     * @param path    需要写入的文件的路径。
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
     *
     * @param fileStatus 需要判断类型的文件状态。
     * @return 如果文件状态是目录，返回"Directory"；否则返回"File"。
     */
    private String getFileType(FileStatus fileStatus) {
        return fileStatus.isDirectory() ? "Directory" : "File";
    }

    /**
     * 将时间戳格式化为"yyyy-MM-dd HH:mm:ss"格式的字符串。
     *
     * @param timestamp 需要格式化的时间戳。
     * @return 返回格式化后的时间字符串。
     */
    private String formatTimestamp(long timestamp) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(timestamp));
    }

    /**
     * 检查指定路径的文件是否存在。
     *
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
     *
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
     *
     * @param path 需要获取大小的文件的路径。
     * @return 返回文件的大小，单位为字节。
     * @throws IOException 如果读取文件状态时发生错误，将抛出此异常。
     */
    public long getFileSize(String path) throws IOException {
        FileStatus fileStatus = fileSystem.getFileStatus(new Path(path));
        return fileStatus.getLen();
    }
}