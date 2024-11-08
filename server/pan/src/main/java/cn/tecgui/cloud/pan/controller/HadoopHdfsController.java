package cn.tecgui.cloud.pan.controller;

import cn.tecgui.cloud.pan.service.HadoopService;
import org.apache.hadoop.fs.Path;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping("/v1/openapi/")
public class HadoopHdfsController {

    private final HadoopService hadoopService;

    public HadoopHdfsController(HadoopService hadoopService) {
        this.hadoopService = hadoopService;
    }

    /**
     * 上传文件到指定路径。
     * @param file 需要上传的文件。
     * @param path 文件上传的目标路径。
     * @return 如果文件上传成功，返回"File uploaded successfully."；否则返回错误信息。
     */
    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file,
                                             @RequestParam("path") String path) {
        try {
            hadoopService.uploadFile(file.getOriginalFilename(), path + "/" + file.getOriginalFilename());
            return ResponseEntity.ok("File uploaded successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

    /**
     * 下载文件。
     * @param path 需要下载的文件路径。
     * @return 如果文件存在，返回一个包含文件输入流的ResponseEntity对象；否则返回状态码为500的ResponseEntity对象。
     */
    @GetMapping("/download")
    public ResponseEntity<InputStream> downloadFile(@RequestParam("path") String path) {
        try {
            InputStream inputStream = hadoopService.downloadFile(path);
            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=" + new Path(path).getName())
                    .body(inputStream);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }

    /**
     * 删除指定路径的文件。
     * @param path 需要删除的文件的路径。
     * @return 如果文件删除成功，返回"File deleted successfully."；如果删除过程中出现异常，返回异常信息。
     */
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteFile(@RequestParam("path") String path) {
        try {
            hadoopService.deleteFile(path);
            return ResponseEntity.ok("File deleted successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

    /**
     * 获取指定路径下的文件列表。
     * @param path 需要列出文件的路径。
     * @return 如果成功，返回一个包含文件名的字符串列表；如果失败，返回HTTP状态码500和空内容。
     */
    @GetMapping("/list")
    public ResponseEntity<List<String>> listFiles(@RequestParam("path") String path) {
        try {
            List<String> files = hadoopService.listFiles(path);
            return ResponseEntity.ok(files);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
}
