package com.pruebas.asociaciones.springboot_jpa_relaciones.exeptions;

import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.FileAlreadyExistsException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HandleExceptionController {

    @ExceptionHandler({HandleFileException.class,
    IllegalArgumentException.class,UnsupportedOperationException.class,FileAlreadyExistsException.class,
    SecurityException.class, DirectoryNotEmptyException.class})
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String,Object> filesMultipartExceptions(Exception ex){
        Map<String,Object> error = new HashMap<>();
        error.put("date", new Date());
        error.put("error", "error al procesar MultipartFiles");
        error.put("message", ex.getMessage());
        error.put("status",HttpStatus.INTERNAL_SERVER_ERROR.value());
        return error;
    }

}
