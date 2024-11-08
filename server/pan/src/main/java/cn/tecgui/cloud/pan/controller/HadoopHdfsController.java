package cn.tecgui.cloud.pan.controller;

import cn.tecgui.cloud.pan.entity.HadoopFileDetail;
import cn.tecgui.cloud.pan.entity.vo.CopyRequestVO;
import cn.tecgui.cloud.pan.entity.vo.FileDetailVO;
import cn.tecgui.cloud.pan.entity.vo.MoveRequestVO;
import cn.tecgui.cloud.pan.service.HadoopService;
import cn.tecgui.cloud.pan.utils.ResponseResult;
import org.apache.hadoop.fs.Path;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/v1/openapi/")
public class HadoopHdfsController {

    private final HadoopService hadoopService;

    public HadoopHdfsController(HadoopService hadoopService) {
        this.hadoopService = hadoopService;
    }

    /**
     * 上传文件到指定路径。
     *
     * @param file 需要上传的文件。
     * @param path 文件上传的目标路径。
     * @return 如果文件上传成功，返回"File uploaded successfully."；否则返回错误信息。
     */
    @PostMapping("/upload")
    public ResponseEntity<Object> uploadFile(@RequestParam("file") MultipartFile file,
                                             @RequestParam("path") String path) {
        try {
            hadoopService.uploadFile(file.getOriginalFilename(), path + "/" + file.getOriginalFilename());
            return ResponseEntity.ok(ResponseResult.success("上传成功"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ResponseResult.failure(500, "Internal Server Error: " + e.getMessage()));
        }
    }

    /**
     * 下载文件。
     *
     * @param path 需要下载的文件路径。
     * @return 如果文件存在，返回一个包含文件输入流的ResponseEntity对象；否则返回状态码为500的ResponseEntity对象。
     */
    @GetMapping("/download")
    public ResponseEntity<Object> downloadFile(@RequestParam("path") String path) {
        try {
            InputStream inputStream = hadoopService.downloadFile(path);
            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=" + new Path(path).getName())
                    .body(inputStream);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ResponseResult.failure(500, "Internal Server Error: " + e.getMessage()));
        }
    }

    /**
     * 删除指定路径的文件。
     *
     * @param path 需要删除的文件的路径。
     * @return 如果文件删除成功，返回"File deleted successfully."；如果删除过程中出现异常，返回异常信息。
     */
    @DeleteMapping("/delete")
    public ResponseEntity<Object> deleteFile(@RequestParam("path") String path) {
        try {
            hadoopService.deleteFile(path);
            return ResponseEntity.ok(ResponseResult.success("删除成功"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ResponseResult.failure(500, "Internal Server Error: " + e.getMessage()));
        }
    }

    /**
     * 获取指定路径下的文件列表。
     *
     * @param path 需要列出文件的路径。
     * @return 如果成功，返回一个包含文件详细信息的FileDetailVO列表；如果失败，返回HTTP状态码500和空内容。
     */
    @GetMapping("/list")
    public ResponseEntity<Object> listFiles(@RequestParam("path") String path) {
        try {
            List<HadoopFileDetail> fileDetails = hadoopService.getFileDetails(path);
            List<FileDetailVO> fileDetailVOS = convertToVO(fileDetails);
            return ResponseEntity.ok(ResponseResult.success(fileDetailVOS));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ResponseResult.failure(500, "Internal Server Error: " + e.getMessage()));
        }
    }

    /**
     * 创建目录。
     *
     * @param path 需要创建的目录路径。
     * @return 如果目录创建成功，返回成功的响应；如果创建失败或发生异常，返回失败的响应。
     */
    @PostMapping("/createDirectory")
    public ResponseEntity<ResponseResult<Void>> createDirectory(@RequestParam String path) {
        try {
            boolean result = hadoopService.createDirectory(path);
            if (result) {
                return ResponseEntity.ok(ResponseResult.success("创建成功"));
            } else {
                return ResponseEntity.status(500).body(ResponseResult.failure(500, "创建目录失败"));
            }
        } catch (IOException e) {
            return ResponseEntity.status(500).body(ResponseResult.failure(500, "Internal Server Error: " + e.getMessage()));
        }
    }

    /**
     * 创建文件。
     *
     * @param path 需要创建的文件的路径。
     * @return 如果文件创建成功，返回一个状态为200的ResponseEntity对象；如果文件创建失败，返回一个状态为500的ResponseEntity对象，并附带错误信息。
     */
    @PostMapping("/createFile")
    public ResponseEntity<ResponseResult<Void>> createFile(@RequestParam String path) {
        try {
            boolean result = hadoopService.createFile(path);
            if (result) {
                return ResponseEntity.ok(ResponseResult.success("创建成功"));
            } else {
                return ResponseEntity.status(500).body(ResponseResult.failure(500, "创建失败"));
            }
        } catch (IOException e) {
            return ResponseEntity.status(500).body(ResponseResult.failure(500, "Internal Server Error: " + e.getMessage()));
        }
    }

    /**
     * 删除文件或目录。
     *
     * @param paths     需要删除的文件或目录的路径列表。
     * @param recursive 是否递归删除，如果为true，则递归删除所有子目录和文件；如果为false，则只删除指定的目录或文件。
     * @return 如果全部删除成功，返回一个包含空列表的成功响应；如果有部分删除失败，返回一个包含失败路径列表的失败响应；如果发生异常，返回一个包含错误信息的失败响应。
     */
    @PostMapping("/delete")
    public ResponseEntity<ResponseResult<List<String>>> deleteFilesOrDirectories(@RequestBody List<String> paths, @RequestParam boolean recursive) {
        try {
            List<String> failedPaths = hadoopService.deleteFilesOrDirectories(paths, recursive);
            if (failedPaths.isEmpty()) {
                return ResponseEntity.ok(ResponseResult.success(failedPaths));
            } else {
                return ResponseEntity.status(500).body(ResponseResult.failure(500, "删除文件失败: " + String.join(", ", failedPaths)));
            }
        } catch (IOException e) {
            return ResponseEntity.status(500).body(ResponseResult.failure(500, "Internal Server Error: " + e.getMessage()));
        }
    }

    /**
     * 移动文件或目录。
     *
     * @param request 包含源路径和目标路径的请求体。
     * @return 如果所有文件或目录都成功移动，返回成功的响应结果；如果有失败的移动操作，返回失败的响应结果，并列出失败的源路径；如果发生IO异常，返回内部服务器错误的响应结果。
     */
    @PostMapping("/move")
    public ResponseEntity<ResponseResult<List<String>>> moveFilesOrDirectories(@RequestBody MoveRequestVO request) {
        try {
            List<String> failedSrcPaths = hadoopService.moveFilesOrDirectories(request.getSrcPaths(), request.getDestPaths());
            if (failedSrcPaths.isEmpty()) {
                return ResponseEntity.ok(ResponseResult.success(failedSrcPaths));
            } else {
                return ResponseEntity.status(500).body(ResponseResult.failure(500, "移动失败: " + String.join(", ", failedSrcPaths)));
            }
        } catch (IOException e) {
            return ResponseEntity.status(500).body(ResponseResult.failure(500, "Internal Server Error: " + e.getMessage()));
        }
    }

    /**
     * 复制文件或目录。
     *
     * @param request 包含源路径和目标路径的请求体。
     * @return 如果所有文件或目录都成功复制，返回一个成功的响应实体，其中包含失败的源路径列表（应为空）。如果有任何文件或目录复制失败，返回一个失败的响应实体，状态码为500，并附带失败的源路径列表。如果在复制过程中发生IO异常，返回一个失败的响应实体，状态码为500，并附带异常信息。
     */
    @PostMapping("/copy")
    public ResponseEntity<ResponseResult<List<String>>> copyFilesOrDirectories(@RequestBody CopyRequestVO request) {
        try {
            List<String> failedSrcPaths = hadoopService.copyFilesOrDirectories(request.getSrcPaths(), request.getDestPaths());
            if (failedSrcPaths.isEmpty()) {
                return ResponseEntity.ok(ResponseResult.success(failedSrcPaths));
            } else {
                return ResponseEntity.status(500).body(ResponseResult.failure(500, "复制失败: " + String.join(", ", failedSrcPaths)));
            }
        } catch (IOException e) {
            return ResponseEntity.status(500).body(ResponseResult.failure(500, "Internal Server Error: " + e.getMessage()));
        }
    }

    /**
     * 读取指定路径的文件内容。
     *
     * @param path 需要读取的文件的路径。
     * @return 如果文件读取成功，返回包含文件内容的ResponseEntity对象；否则返回包含错误信息的ResponseEntity对象。
     */
    @GetMapping("/readFile")
    public ResponseEntity<ResponseResult<String>> readFile(@RequestParam String path) {
        try {
            String content = hadoopService.readFileContent(path);
            return ResponseEntity.ok(ResponseResult.success(content));
        } catch (IOException e) {
            return ResponseEntity.status(500).body(ResponseResult.failure(500, "Internal Server Error: " + e.getMessage()));
        }
    }

    /**
     * 将内容写入指定路径的文件。
     *
     * @param path    需要写入内容的文件的路径。
     * @param content 需要写入的内容。
     * @return 如果文件写入成功，返回一个状态为200的ResponseEntity对象；如果发生IOException异常，返回一个状态为500的ResponseEntity对象，并附带错误信息。
     */
    @PostMapping("/writeFile")
    public ResponseEntity<ResponseResult<Void>> writeFile(@RequestParam String path, @RequestParam String content) {
        try {
            hadoopService.writeFileContent(path, content);
            return ResponseEntity.ok(ResponseResult.success(null));
        } catch (IOException e) {
            return ResponseEntity.status(500).body(ResponseResult.failure(500, "Internal Server Error: " + e.getMessage()));
        }
    }

    /**
     * 将HadoopFileDetail列表转换为FileDetailVO列表。
     *
     * @param fileDetails HadoopFileDetail的列表。
     * @return 返回转换后的FileDetailVO列表，每个FileDetailVO包含文件名、文件路径、文件大小、文件类型和更新时间。
     */
    private List<FileDetailVO> convertToVO(List<HadoopFileDetail> fileDetails) {
        return fileDetails.stream()
                .map(detail -> new FileDetailVO(
                        detail.getFileName(),
                        detail.getFilePath(),
                        detail.getFileSize(),
                        detail.getFileType(),
                        detail.getModificationTime(),
                        detail.getPermission()))
                .collect(Collectors.toList());
    }
}
