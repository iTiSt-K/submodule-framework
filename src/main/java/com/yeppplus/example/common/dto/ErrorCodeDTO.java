package com.yeppplus.example.common.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErrorCodeDTO {
    private String code;
    private String messageKey;
    private String description;
    private String condition;

    public ErrorCodeDTO(String code, String messageKey, String description, String condition) {
        this.code = code;
        this.messageKey = messageKey;
        this.description = description;
        this.condition = condition;
    }
}