package cn.tecgui.bigdata.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 请求 DTO，用于封装 AI 内容操作的输入内容
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContentRequestDTO {
    private String content;
}

