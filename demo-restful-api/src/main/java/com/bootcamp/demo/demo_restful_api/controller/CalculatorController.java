package com.bootcamp.demo.demo_restful_api.controller;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@ResponseBody
public class CalculatorController {

  @GetMapping(value = "/sum/{x}/{y}", produces = "text/html")
  public String sum(@PathVariable Integer x, @PathVariable Integer y) {
    Integer result = x + y;
    return "<html><body><h2>Result: " + result + "</h2>" +
           "<img src='https://dl-file.cyberlink.com/web/content/b2161/elder%20meme%20example%201.jpg' alt='Result Image' width='400' height='300'/></body></html>";
  }

  @GetMapping(value = "/subtract/{x}/{y}", produces = "text/html")
  public String subtract(@PathVariable Integer x, @PathVariable Integer y) {
    Integer result = x - y;
    return "<html><body><h2>Result: " + result + "</h2>" +
           "<img src='https://dl-file.cyberlink.com/web/content/b2161/elder%20meme%20example%201.jpg' alt='Result Image' width='400' height='300'/></body></html>";
  }

  @GetMapping(value = "/multiple/{x}/{y}", produces = "text/html")
  public String multiple(@PathVariable double x, @PathVariable double y) {
    double result = BigDecimal.valueOf(x)
        .multiply(BigDecimal.valueOf(y))
        .doubleValue();
    return "<html><body><h2>Result: " + result + "</h2>" +
           "<img src='https://dl-file.cyberlink.com/web/content/b2161/elder%20meme%20example%201.jpg' alt='Result Image' width='400' height='300'/></body></html>";
  }

  @GetMapping(value = "/divide", produces = "text/html")
  public String divide(@RequestParam double x, @RequestParam double y) {
    double result = BigDecimal.valueOf(x)
        .divide(BigDecimal.valueOf(y), 10000, RoundingMode.HALF_UP)
        .doubleValue();
    return "<html><body><h2>Result: " + result + "</h2>" +
           "<img src='https://dl-file.cyberlink.com/web/content/b2161/elder%20meme%20example%201.jpg' alt='Result Image' width='400' height='300'/></body></html>";
  }


}