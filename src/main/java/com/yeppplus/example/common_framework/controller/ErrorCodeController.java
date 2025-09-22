package com.yeppplus.example.common_framework.controller;

import com.yeppplus.example.common.dto.ApiResponseDTO;
import com.yeppplus.example.common.dto.ErrorCodeDTO;
import com.yeppplus.example.common.enums.ErrorCode;
import com.yeppplus.example.common.util.MessageUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/docs")
public class ErrorCodeController {

    private final MessageUtil messageUtil;

    public ErrorCodeController(MessageUtil messageUtil) {
        this.messageUtil = messageUtil;
    }

    @Operation(summary = "Get error code list", description = "Returns the list of all error codes, their descriptions, and conditions")
    @ApiResponse(responseCode = "200", description = "Successful operation",
        content = @Content(schema = @Schema(implementation = ApiResponseDTO.class)))
    @GetMapping("/error-codes")
    public ResponseEntity<ApiResponseDTO<List<ErrorCodeDTO>>> getErrorCodes() {
        List<ErrorCodeDTO> errorCodes = Arrays.stream(ErrorCode.values())
            .map(errorCode -> new ErrorCodeDTO(
                errorCode.getCode(),
                errorCode.getMessageKey(),
                messageUtil.getMessage(errorCode.getMessageKey()),
                errorCode.getCondition()
            ))
            .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponseDTO.success(errorCodes));
    }
}