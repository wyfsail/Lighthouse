package cn.tecgui.bigdata.controller;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.sys.SysFile;
import cn.tecgui.bigdata.mapper.sys.SysFileMapper;
import cn.tecgui.bigdata.utils.BaiduBosUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.Date;

@RestController
@RequestMapping("/file")
@Tag(name = "文件接口")
@Slf4j
public class FileController {

    @Autowired
    private SysFileMapper sysFileMapper;

    @Autowired
    private BaiduBosUtils baiduBosUtils;

    @PostMapping("/upload")
    public SaResult upload(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return SaResult.error("文件为空");
        }
        // 优先尝试上传到百度云BOS
        try {
             String url = baiduBosUtils.uploadFile(file);
             return SaResult.ok("上传成功").setData(url);
        } catch (Exception e) {
            log.error("Baidu BOS upload failed, fallback to database storage", e);
            // Fallback to DB storage if BOS fails
            try {
                SysFile sysFile = new SysFile();
                sysFile.setFileName(file.getOriginalFilename());
                sysFile.setContentType(file.getContentType());
                sysFile.setFileData(file.getBytes());
                sysFile.setFileSize(file.getSize());
                sysFile.setCreateTime(new Date());
                sysFile.setDeleted(0);
                
                sysFileMapper.insert(sysFile);
                
                // 返回数据库文件访问路径
                return SaResult.ok("上传成功").setData("/file/view/" + sysFile.getId());
            } catch (IOException ex) {
                log.error("上传失败", ex);
                return SaResult.error("上传失败");
            }
        }
    }

    @GetMapping("/view/{id}")
    public void view(@PathVariable String id, HttpServletResponse response) {
        try {
            SysFile sysFile = sysFileMapper.selectById(id);
            if (sysFile == null || sysFile.getFileData() == null) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            response.setContentType(sysFile.getContentType());
            response.setContentLengthLong(sysFile.getFileSize());
            // 如果需要下载而不是预览，可以添加 Content-Disposition 头
            // response.setHeader("Content-Disposition", "attachment; filename=" + URLEncoder.encode(sysFile.getFileName(), "UTF-8"));

            try (OutputStream os = response.getOutputStream()) {
                os.write(sysFile.getFileData());
                os.flush();
            }
        } catch (Exception e) {
            log.error("读取文件失败", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}
