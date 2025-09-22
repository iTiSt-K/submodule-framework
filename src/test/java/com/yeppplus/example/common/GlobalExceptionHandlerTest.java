package com.yeppplus.example.common;

import com.yeppplus.example.common.config.MessageSourceConfig;
import com.yeppplus.example.common.dto.ApiResponseDTO;
import com.yeppplus.example.common.enums.ErrorCode;
import com.yeppplus.example.common.exception.BusinessException;
import com.yeppplus.example.common.exception.GlobalExceptionHandler;
import com.yeppplus.example.common.util.MessageUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

public class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler exceptionHandler;
    private MessageUtil messageUtil;

    @BeforeEach
    void setUp() {
        MessageSource messageSource = new MessageSourceConfig().messageSource();
        messageUtil = new MessageUtil(messageSource);
        exceptionHandler = new GlobalExceptionHandler(messageUtil);
    }

    @Test
    void testHandleBusinessException() {
        BusinessException ex = new BusinessException(ErrorCode.INVALID_INPUT);
        ResponseEntity<ApiResponseDTO<Object>> response = exceptionHandler.handleBusinessException(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("1001", response.getBody().getCode());
        // assertEquals("Invalid input provided.", response.getBody().getMessage());
    }
}