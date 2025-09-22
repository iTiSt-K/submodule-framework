package com.yeppplus.example.common.enums;

public enum ErrorCode {
    INVALID_INPUT("1001", "error.invalid.input", "When the provided input is invalid or malformed"),
    RESOURCE_NOT_FOUND("1002", "error.resource.not.found", "When the requested resource does not exist"),
    SERVER_ERROR("9999", "error.server", "When an unexpected server error occurs");

    private final String code;
    private final String messageKey;
    private final String condition;

    ErrorCode(String code, String messageKey, String condition) {
        this.code = code;
        this.messageKey = messageKey;
        this.condition = condition;
    }

    public String getCode() {
        return code;
    }

    public String getMessageKey() {
        return messageKey;
    }

    public String getCondition() {
        return condition;
    }
}