package com.mukesh.internSetuBe.exceptions;


import com.mukesh.internSetuBe.exceptions.custom.AccountNotActiveException;
import jakarta.persistence.EntityNotFoundException;
import org.hibernate.DuplicateMappingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotActiveException.class)
    public ResponseEntity<ApiExceptionRes> handleAccountNotActiveException(AccountNotActiveException ex) {
        ApiExceptionRes apiExceptionRes = new ApiExceptionRes(ex.getMessage(), HttpStatus.FORBIDDEN);
        return ResponseEntity.status(apiExceptionRes.getStatus()).body(apiExceptionRes);
    }

    @ExceptionHandler(DuplicateMappingException.class)
    public ResponseEntity<ApiExceptionRes> handleDuplicateMappingException(DuplicateMappingException ex) {
        ApiExceptionRes apiExceptionRes =new ApiExceptionRes(ex.getMessage(), HttpStatus.CONFLICT);
        return ResponseEntity.status(apiExceptionRes.getStatus()).body(apiExceptionRes);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiExceptionRes> handleEntityNotFoundException (EntityNotFoundException ex) {
        ApiExceptionRes apiExceptionRes =new ApiExceptionRes(ex.getMessage(), HttpStatus.NOT_FOUND);
        return ResponseEntity.status(apiExceptionRes.getStatus()).body(apiExceptionRes);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiExceptionRes> handleBadCredentialsException(BadCredentialsException ex) {
        ApiExceptionRes apiExceptionRes =new ApiExceptionRes(ex.getMessage(), HttpStatus.BAD_REQUEST);
        return ResponseEntity.status(apiExceptionRes.getStatus()).body(apiExceptionRes);
    }




    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiExceptionRes> handleRuntimeException(RuntimeException ex) {
        ApiExceptionRes apiExceptionRes = new ApiExceptionRes(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        return ResponseEntity.status(apiExceptionRes.getStatus()).body(apiExceptionRes);
    }

}
