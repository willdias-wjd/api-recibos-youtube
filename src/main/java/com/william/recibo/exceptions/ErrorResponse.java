package com.william.recibo.exceptions;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ErrorResponse {
    private String message;
    private Integer status;
    private String path;
    private LocalDateTime timestamp;
}
