package com.bootcamp.demo.demo_sb001.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import java.io.IOException;
import java.net.URL;
import java.io.InputStream;


@Controller
@ResponseBody
public class HelloWorldController {
  @GetMapping(value = "/hello")
  public String helloWorld() {
    return "HelloWorld";
  }

  @GetMapping(value = "/hey")
  public String hey() {
    return "Hey Hey YoYo";
  }

  



// ---------------------------

  @GetMapping(value = "/morning", produces = MediaType.IMAGE_JPEG_VALUE)
  public ResponseEntity<byte[]> morning() throws IOException {
    // 從網路獲取圖片
    String imageUrl =
        "https://dl-file.cyberlink.com/web/content/b2161/elder%20meme%20example%201.jpg";

    URL url = new URL(imageUrl);
    InputStream inputStream = url.openStream();
    byte[] imageBytes = inputStream.readAllBytes();
    inputStream.close();

    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.IMAGE_JPEG);

    return ResponseEntity.ok().headers(headers).body(imageBytes);
  }
}
