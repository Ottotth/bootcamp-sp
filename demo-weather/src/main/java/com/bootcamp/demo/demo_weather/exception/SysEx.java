package com.bootcamp.demo.demo_weather.exception;

public enum SysEx {
  PARAM_NOT_FOUND(90000, "Parameter not found"),
  SERVER_ERROR(91000, "Internal server error"),
  WORNG_DATA_TYPE(92000, "Wrong data type"),
  ERROR_404(93000, "ERROR"),
  CLIENT_ERROR(94000, "Client error");
  
  private final int code;
  private final String message;

  private SysEx(int code, String message) {
    this.code = code;
    this.message = message;
  }

  public String getMessage() {
    return message;
  }

  public int getCode() {
    return code;
  }
}
