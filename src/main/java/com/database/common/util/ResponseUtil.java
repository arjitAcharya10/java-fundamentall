package com.database.common.util;

import com.database.common.constant.ServerResponseCodeConstant;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public class ResponseUtil {

    public static ApiResponse<Object> getSuccessResponse(String message) {
        return ApiResponse.builder()
                .code(ServerResponseCodeConstant.SUCCESS)
                .message(message)
                .httpStatus(HttpStatus.OK)
                .timestamp(LocalDateTime.now())
                .build();
    }


    public static <T> ApiResponse<T> getSuccessfulApiResponse(T data, String message) {
        return ApiResponse.<T>builder()
                .code(ServerResponseCodeConstant.SUCCESS)
                .message(message)
                .data(data)
                .httpStatus(HttpStatus.OK)
                .isAsyncRequest(false)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static ApiResponse<Object> getFailureResponse(String message) {
        return ApiResponse.builder()
                .code(ServerResponseCodeConstant.BAD_REQUEST)
                .message(message)
                .httpStatus(HttpStatus.BAD_REQUEST)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static ApiResponse<?> getUnAuthorized(String message) {
        return ApiResponse.builder()
                .code(ServerResponseCodeConstant.UNAUTHORIZED)
                .message(message)
                .httpStatus(HttpStatus.UNAUTHORIZED)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static <T> ApiResponse<T> getInternalServerErrorResponse(String message) {
        return ApiResponse.<T>builder() //instead of creating an object and calling multiple setters, we construct the object by specifying its field
                .code(ServerResponseCodeConstant.SERVER_ERROR)
                .message(message)
                .httpStatus(HttpStatus.INTERNAL_SERVER_ERROR)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static ApiResponse<Object> getNotFoundResponse(String message) {
        return ApiResponse.builder()
                .code(ServerResponseCodeConstant.NOT_FOUND)
                .message(message)
                .httpStatus(HttpStatus.NOT_FOUND)
                .timestamp(LocalDateTime.now())
                .build();
    }
}