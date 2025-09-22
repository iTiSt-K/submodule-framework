package com.yeppplus.example.common.exception;

import com.yeppplus.example.common.dto.ApiResponseDTO;
import com.yeppplus.example.common.enums.ErrorCode;
import com.yeppplus.example.common.util.MessageUtil;

import io.swagger.v3.oas.annotations.Hidden;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

// @Hidden // 추가: Swagger OpenAPI 생성 시 이 클래스를 무시
@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    private final MessageUtil messageUtil;

    public GlobalExceptionHandler(MessageUtil messageUtil) {
        this.messageUtil = messageUtil;
    }

    // 비즈니스 예외 처리
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponseDTO<Object>> handleBusinessException(BusinessException ex) {
        logger.warn("BusinessException occurred: code={}, message={}", ex.getCode(), ex.getMessage());
        String message = messageUtil.getMessage(ex.getMessage(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponseDTO.error(ex.getCode(), message));
    }

    // 유효성 검사 실패 처리
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseDTO<Object>> handleValidationException(MethodArgumentNotValidException ex) {
        logger.warn("Validation failed: {}", ex.getMessage());
        String message = messageUtil.getMessage(ErrorCode.INVALID_INPUT.getMessageKey(), 
            ex.getBindingResult().getAllErrors().get(0).getDefaultMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponseDTO.error(ErrorCode.INVALID_INPUT.getCode(), message));
    }

    // 타입 유효성 실패 처리
    @ExceptionHandler(TypeMismatchException.class)
    public ResponseEntity<ApiResponseDTO<Object>> handleTypeMismatchException(TypeMismatchException ex) {
        logger.warn("Type mismatch occurred: {}", ex.getMessage());
        String message = messageUtil.getMessage(ErrorCode.INVALID_INPUT.getMessageKey(), 
            "Invalid input format: " + ex.getValue());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponseDTO.error(ErrorCode.INVALID_INPUT.getCode(), message));
    }

    // 일반 예외 처리
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseDTO<Object>> handleGeneralException(Exception ex) {
        logger.error("Unexpected error occurred: ", ex);
        String message = messageUtil.getMessage(ErrorCode.SERVER_ERROR.getMessageKey(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponseDTO.error(ErrorCode.SERVER_ERROR.getCode(), message));
    }
}