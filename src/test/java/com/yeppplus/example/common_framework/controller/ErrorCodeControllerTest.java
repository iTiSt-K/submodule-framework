package com.yeppplus.example.common_framework.controller;

import com.yeppplus.example.common.config.CommonFrameworkAutoConfiguration;
import com.yeppplus.example.common.dto.ApiResponseDTO;
import com.yeppplus.example.common.dto.ErrorCodeDTO;
import com.yeppplus.example.common.enums.ErrorCode;
import com.yeppplus.example.common.util.MessageUtil;
import com.yeppplus.example.common_framework.controller.ErrorCodeController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ErrorCodeController.class)
@Import(CommonFrameworkAutoConfiguration.class)
public class ErrorCodeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testGetErrorCodes() throws Exception {
        mockMvc.perform(get("/api/docs/error-codes")
                .header("Accept-Language", "ko"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.code").value("0000"))
            .andExpect(jsonPath("$.data[0].code").value("1001"))
            .andExpect(jsonPath("$.data[0].description").value("유효하지 않은 입력입니다."));
    }
}