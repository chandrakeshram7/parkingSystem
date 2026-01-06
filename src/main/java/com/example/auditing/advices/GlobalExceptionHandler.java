package com.example.auditing.advices;

import com.example.auditing.exceptions.AlreadyCheckedOutException;
import com.example.auditing.exceptions.NoSlotsAvailableException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<APIResponse<?>> handleUniqueConstraint(DataIntegrityViolationException exception){
        APIError apiError = APIError.builder().status(HttpStatus.BAD_REQUEST).message("Vehicle number shall be unique").build();
        return new ResponseEntity<>(new APIResponse<>(apiError), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler
    public ResponseEntity<APIResponse<?>> handleValidationError(MethodArgumentNotValidException exception){
        List<String> subErrs = exception.getBindingResult()
                .getFieldErrors().stream()
                .map(fieldError -> fieldError.getDefaultMessage())
                .toList();
        APIError apiError = APIError.builder().message("Validation Error").status(HttpStatus.BAD_REQUEST).subErrors(subErrs).build();
        return new ResponseEntity<>(new APIResponse<>(apiError), HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler
    public ResponseEntity<APIResponse<?>> handleAlreadyCheckedOutException(AlreadyCheckedOutException exception){
        APIError apiError = APIError.builder().status(HttpStatus.CONFLICT).message(exception.getMessage()).build();
        return new ResponseEntity<>(new APIResponse<>(apiError) , HttpStatus.CONFLICT);
    }

    @ExceptionHandler(exception = {NoSlotsAvailableException.class})
    public ResponseEntity<APIResponse<?>> handleNoSlotsAvailableException(NoSlotsAvailableException exception){
        APIError apiError = APIError.builder().status(HttpStatus.CONFLICT).message(exception.getMessage()).build();
        return new ResponseEntity<>(new APIResponse<>(apiError) , HttpStatus.CONFLICT);
    }

    @ExceptionHandler( exception = NoSuchElementException.class)
    public ResponseEntity<APIResponse<?>> handleNoSuchElementException(NoSuchElementException exception){
        APIError apiError = APIError.builder().status(HttpStatus.NOT_FOUND).message(exception.getMessage()).build();
        return new ResponseEntity<>(new APIResponse<>(apiError), HttpStatus.NOT_FOUND);
    }

}
