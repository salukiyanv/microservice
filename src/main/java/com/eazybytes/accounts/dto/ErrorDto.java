package com.eazybytes.accounts.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data @AllArgsConstructor
public class ErrorDto {
    private String path;
    private HttpStatus statusCode;
    private String errorMessage;
    private LocalDateTime errorTime;
}
