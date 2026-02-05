package com.bootcamp.demo.demo_weather.exception;

import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.RestClientException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

// Find Exception Global 
@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(value = IllegalArgumentException.class)
  public ExceptionDTO handleIllegalArgException(IllegalArgumentException e){
    return ExceptionDTO.builder()
        .code(SysEx.PARAM_NOT_FOUND.getCode())
        .message(SysEx.PARAM_NOT_FOUND.getMessage() 
        + " " + e.getMessage())
        .build();
  }

  @ExceptionHandler(value = NoResourceFoundException.class)
    public ExceptionDTO handleIOException(NoResourceFoundException e){
      return ExceptionDTO.builder()
          .code(SysEx.SERVER_ERROR.getCode())
          .message(SysEx.SERVER_ERROR.getMessage() 
          + " " + e.getMessage())
          .build();
  }


@ExceptionHandler(value = MissingServletRequestParameterException.class)
  public ExceptionDTO handleException(MissingServletRequestParameterException e){
    return ExceptionDTO.builder()
        .code(SysEx.WORNG_DATA_TYPE.getCode())
        .message(SysEx.WORNG_DATA_TYPE.getMessage() 
        + " " + e.getMessage())
        .build();
  }


  @ExceptionHandler(value = RestClientException.class)
  public ExceptionDTO handleHttpClientException(RestClientException e){
    return ExceptionDTO.builder()
        .code(SysEx.CLIENT_ERROR.getCode())
        .message(SysEx.CLIENT_ERROR.getMessage() 
          + " " + e.getMessage())
          .build();
    }
  }
