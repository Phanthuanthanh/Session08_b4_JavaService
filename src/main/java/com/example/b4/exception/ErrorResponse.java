package com.example.b4.exception;

public record ErrorResponse(int status, String error, String message, String timestamp) {
}

