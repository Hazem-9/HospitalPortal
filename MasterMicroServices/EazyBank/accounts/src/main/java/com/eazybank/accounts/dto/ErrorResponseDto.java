package com.eazybytes.accounts.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.time.LocalTime;
@Data @AllArgsConstructor

public class ErrorResponseDto {
    private String apiPath;
    private String errorMsg;
    private LocalTime errorTime;
    private HttpStatus errorCode;

    public ErrorResponseDto(String description, HttpStatus httpStatus, String message, LocalDateTime now) {
    }
}
