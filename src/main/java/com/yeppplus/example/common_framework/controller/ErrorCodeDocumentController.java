package com.yeppplus.example.common_framework.controller;

import com.yeppplus.example.common.dto.ErrorCodeDTO;
import com.yeppplus.example.common.enums.ErrorCode;
import com.yeppplus.example.common.util.MessageUtil;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/docs")
public class ErrorCodeDocumentController {

    private final MessageUtil messageUtil;

    public ErrorCodeDocumentController(MessageUtil messageUtil) {
        this.messageUtil = messageUtil;
    }

    @GetMapping(value = "/error-codes/html", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> getErrorCodesHtml() {
        List<ErrorCodeDTO> errorCodes = Arrays.stream(ErrorCode.values())
            .map(errorCode -> new ErrorCodeDTO(
                errorCode.getCode(),
                errorCode.getMessageKey(),
                messageUtil.getMessage(errorCode.getMessageKey()),
                errorCode.getCondition()
            ))
            .collect(Collectors.toList());

        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html><html><head><title>Error Code List</title>")
            .append("<style>table {border-collapse: collapse; width: 100%;}")
            .append("th, td {border: 1px solid black; padding: 8px; text-align: left;}")
            .append("th {background-color: #f2f2f2;}</style>")
            .append("</head><body>")
            .append("<h2>Error Code List</h2>")
            .append("<table><tr><th>Code</th><th>Message Key</th><th>Description</th></tr>");

        for (ErrorCodeDTO dto : errorCodes) {
            html.append("<tr>")
                .append("<td>").append(dto.getCode()).append("</td>")
                .append("<td>").append(dto.getMessageKey()).append("</td>")
                .append("<td>").append(dto.getDescription()).append("</td>")
                .append("</tr>");
        }

        html.append("</table></body></html>");
        return ResponseEntity.ok(html.toString());
    }
}