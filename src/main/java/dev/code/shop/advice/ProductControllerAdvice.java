package dev.code.shop.advice;

import dev.code.shop.exceptions.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ProductControllerAdvice {

    @ExceptionHandler(value = ProductNotFoundException.class)
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    public String getErrorMessage(ProductNotFoundException ex) {
        return ex.getMessage();
    }
}
