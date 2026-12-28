package com.database.common.util;

import com.database.common.constant.ServerResponseCodeConstant;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public class ResponseUtil {

    public static ApiResponse getSuccessResponse(String message) {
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

    public static ApiResponse getFailureResponse(String message) {
        return ApiResponse.builder()
                .code(ServerResponseCodeConstant.FAILURE)
                .message(message)
                .httpStatus(HttpStatus.BAD_REQUEST)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static ApiResponse getUnAuthorized(String message) {
        return ApiResponse.builder()
                .code(ServerResponseCodeConstant.FAILURE)
                .message(message)
                .httpStatus(HttpStatus.UNAUTHORIZED)
                .timestamp(LocalDateTime.now())
                .build();
    }
}