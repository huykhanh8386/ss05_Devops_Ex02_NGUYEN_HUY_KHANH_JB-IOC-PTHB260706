package com.example.customerservices.Exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // 404: Không tìm thấy khách hàng
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponseError> handleNotFound(ResourceNotFoundException ex) {
        return buildError(HttpStatus.NOT_FOUND, ex.getMessage());
    }
    // 401: Sai email hoặc mật khẩu
    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ApiResponseError> handleLogin(InvalidCredentialsException ex) {
        return buildError(HttpStatus.UNAUTHORIZED, ex.getMessage());
    }
    // 400: Dữ liệu không hợp lệ
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseError> handleValidation(MethodArgumentNotValidException ex) {
        return buildError(HttpStatus.BAD_REQUEST, "Invalid request data");
    }

    // 400: Sai định dạng JSON hoặc tham số
    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ApiResponseError> handleInvalidRequest(Exception ex) {
        return buildError(HttpStatus.BAD_REQUEST, "Invalid request");
    }
    // 409: Vi phạm ràng buộc database
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponseError> handleConflict(DataIntegrityViolationException ex) {
        return buildError(HttpStatus.CONFLICT, "Data constraint violated");
    }
    // Xử lý các lỗi nghiệp vụ khác
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiResponseError> handleStatus(ResponseStatusException ex) {
        return buildError(HttpStatus.valueOf(ex.getStatusCode().value()), ex.getReason());
    }
    private ResponseEntity<ApiResponseError> buildError(HttpStatus status, String message) {
        ApiResponseError error = new ApiResponseError(
                LocalDateTime.now().withNano(0),
                status.value(),
                status.getReasonPhrase(),
                message
        );
        return ResponseEntity.status(status).body(error);}
}
