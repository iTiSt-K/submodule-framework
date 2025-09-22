package com.yeppplus.example.common.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ApiResponseDTO<T> {
    private String code;
    private String message;
    private T data;

    // 성공 응답 생성
    public static <T> ApiResponseDTO<T> success(T data) {
        ApiResponseDTO<T> response = new ApiResponseDTO<>();
        response.setCode("0000");
        response.setMessage("Operation completed successfully");
        response.setData(data);
        return response;
    }

    // 실패 응답 생성
    public static <T> ApiResponseDTO<T> failure(String code, String message) {
        ApiResponseDTO<T> response = new ApiResponseDTO<>();
        response.setCode(code);
        response.setMessage(message);
        return response;
    }

    // 예외 응답 생성
    public static <T> ApiResponseDTO<T> error(String code, String message) {
        return failure(code, message);
    }
}