package cn.tecgui.sso.utils.file;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class FileResult {
    private Integer errno;
    private String message;
    private Map<String, Object> data = new HashMap<>();

    public FileResult(Integer errno, String message, Map<String, Object> data) {
        this.errno = errno;
        this.message = message;
        this.data = data;
    }
}
