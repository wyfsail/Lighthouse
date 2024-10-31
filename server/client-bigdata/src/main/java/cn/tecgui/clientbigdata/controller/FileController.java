package cn.tecgui.clientbigdata.controller;

import cn.dev33.satoken.util.SaResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.dromara.x.file.storage.core.FileInfo;
import org.dromara.x.file.storage.core.FileStorageService;
import org.dromara.x.file.storage.core.get.ListFilesResult;
import org.dromara.x.file.storage.core.get.ListFilesSupportInfo;
import org.dromara.x.file.storage.core.get.RemoteFileInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.logging.Logger;

@RestController
@RequestMapping("/file")
@Tag(name = "文件接口")
@Slf4j
public class FileController {
    @Autowired
    private FileStorageService fileStorageService;//注入实列

    @PostMapping("/image")
    public SaResult uploadImage(MultipartFile file) {
        FileInfo fileInfo=fileStorageService.of(file).setPath("images/").upload();
        return SaResult.ok().setData(fileInfo);
    }

    @GetMapping("/get")
    public OutputStream getFile(String url) {
        FileInfo fileInfo = fileStorageService.getFileInfoByUrl(url);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        fileStorageService.download(fileInfo).outputStream(out);
        return out;
    }

    @GetMapping("/list")
    public String getFileList(){
        ListFilesSupportInfo isSupportListFiles = fileStorageService.isSupportListFiles();

//列举文件及目录
        ListFilesResult result = fileStorageService.listFiles().setPath("/").listFiles();
        result.getDirList().forEach(info -> log.info("目录：{}", info));
        log.info("列举目录完成，共 {} 个目录", result.getDirList().size());
        result.getFileList().forEach(info -> log.info("文件：{}", info));
        log.info("列举文件完成，共 {} 个文件", result.getFileList().size());
        log.info("列举文件全部结果：{}", result);


//其它更多参数
        ListFilesResult result2 = fileStorageService.listFiles()
                .setPath("/") // 指定目录
                .setMaxFiles(10) //要列举的最大文件及目录数量
                .setFilenamePrefix("abc") // 文件名前缀
                .setMarker("123456") //列举的起始位置，从上一次列举结果中获取
                .listFiles();

//列表是否被截断，就是当前目录下还有其它文件或目录超出最大数量未被列举
        log.info("列表是否被截断：{}", result2.getIsTruncated());
        log.info("下次列举的起始位置：{}", result2.getNextMarker());
        return null;
    }
}
