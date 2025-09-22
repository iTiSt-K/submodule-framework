package com.yeppplus.example.common;

import com.yeppplus.example.common.dto.ApiResponseDTO;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ApiResponseDTOTest {

    @Test
    void testSuccessResponse() {
        String data = "test data";
        ApiResponseDTO<String> response = ApiResponseDTO.success(data);

        assertEquals("0000", response.getCode());
        assertEquals("Operation completed successfully", response.getMessage());
        assertEquals(data, response.getData());
    }

    @Test
    void testFailureResponse() {
        ApiResponseDTO<String> response = ApiResponseDTO.failure("1001", "Invalid input");

        assertEquals("1001", response.getCode());
        assertEquals("Invalid input", response.getMessage());
        assertNull(response.getData());
    }

    @Test
    void testErrorResponse() {
        ApiResponseDTO<String> response = ApiResponseDTO.error("9999", "Server error");

        assertEquals("9999", response.getCode());
        assertEquals("Server error", response.getMessage());
        assertNull(response.getData());
    }
}