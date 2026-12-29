package com.database.common.exception;

import com.database.common.exception.handler.BadRequestException;
import com.database.common.exception.handler.NotFoundException;
import com.database.common.util.ApiResponse;
import com.database.common.util.ResponseUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice // exception occur in diff con restControllerAdvice handle rest controller
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class) //handle garxa diff type of specific exception
    public ResponseEntity<ApiResponse<?>> handleGeneric(RuntimeException ex) {
        log.error("Unhandled exception occurred: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ResponseUtil.getInternalServerErrorResponse("Something went wrong on the server"));
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleNotFoundException(NotFoundException ex) {
        ApiResponse<Object> apiResponse = ResponseUtil.getNotFoundResponse(ex.getMessage());
        return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse<Object>> handleBadRequestException(BadRequestException ex) {
        ApiResponse<Object> apiResponse = ResponseUtil.getFailureResponse(ex.getMessage());
        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AccessDeniedException.class) //spring security built in exception for authorization
    public ResponseEntity<ApiResponse<?>> handleAccessDenied(AccessDeniedException ex) {
        ApiResponse<?> apiResponse = ResponseUtil.getUnAuthorized(ex.getMessage());
        return new ResponseEntity<>(apiResponse, HttpStatus.UNAUTHORIZED);
    }

}
