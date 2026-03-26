package com.task.dealer.vechical.exception;


import com.task.dealer.vechical.dto.response.ApiErrorResponse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiErrorResponse> handleValidationExceptions(
      MethodArgumentNotValidException ex) {

    Map<String, String> errors = new HashMap<>();
    for (FieldError error : ex.getBindingResult().getFieldErrors()) {
      errors.put(error.getField(), error.getDefaultMessage());
    }

    ApiErrorResponse errorResponse =
        new ApiErrorResponse(HttpStatus.BAD_REQUEST.name(), errors, LocalDateTime.now());

    return ResponseEntity.badRequest().body(errorResponse);
  }



  @ExceptionHandler(ValidationException.class)
  public ResponseEntity<ApiErrorResponse> handleValidationException(ValidationException ex) {
    ApiErrorResponse errorResponse =
        new ApiErrorResponse(
            ex.getHttpStatus().name(),
            Map.of("message", ex.getMessage()),
            LocalDateTime.now());
    return ResponseEntity.status(ex.getHttpStatus())
        .contentType(MediaType.APPLICATION_JSON)
        .body(errorResponse);
  }

  @ExceptionHandler(MethodArgumentTypeMismatchException.class)
  public ResponseEntity<ApiErrorResponse> handleValidationException(
      MethodArgumentTypeMismatchException ex) {
    ApiErrorResponse errorResponse =
        new ApiErrorResponse(
            HttpStatus.BAD_REQUEST.name(),
            Map.of("message", ex.getMessage()),
            LocalDateTime.now());
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
  }

  @ExceptionHandler(ConstraintViolationException.class)
  public ResponseEntity<ApiErrorResponse> handleConstraintViolationException(
      ConstraintViolationException ex) {
    ApiErrorResponse errorResponse =
        new ApiErrorResponse(
            HttpStatus.BAD_REQUEST.name(),
            Map.of("message", ex.getMessage()),
            LocalDateTime.now());
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
  }

  @ExceptionHandler(NoResourceFoundException.class)
  public ResponseEntity<ApiErrorResponse> handleNoResourceFoundException(
      NoResourceFoundException ex) {
    ApiErrorResponse errorResponse =
        new ApiErrorResponse(
            HttpStatus.NOT_FOUND.name(),
            Map.of("message", ex.getMessage()),
            LocalDateTime.now());
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
  }

  @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
  public ResponseEntity<ApiErrorResponse> handleHttpRequestMethodNotSupportedException(
      HttpRequestMethodNotSupportedException ex) {
    ApiErrorResponse errorResponse =
        new ApiErrorResponse(
            HttpStatus.METHOD_NOT_ALLOWED.name(),
            Map.of("message", ex.getMessage()),
            LocalDateTime.now());
    return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(errorResponse);
  }

  @ExceptionHandler(AuthorizationDeniedException.class)
  public ResponseEntity<ApiErrorResponse> handleAuthorizationDeniedException(
      AuthorizationDeniedException ex) {
    ApiErrorResponse errorResponse =
        new ApiErrorResponse(
            HttpStatus.FORBIDDEN.name(),
            Map.of("message", ex.getMessage()),
            LocalDateTime.now());
    return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
  }


  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiErrorResponse> handleGenericException(Exception ex) {

    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(
            new ApiErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.name(),
                Map.of("message", "Internal Server Error"),
                LocalDateTime.now()));
  }


}
