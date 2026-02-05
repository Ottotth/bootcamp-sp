package com.bootcamp.demo.demo_thyme;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


// not returning JSON , returning HTML
// so no need @RestControllerß
@Controller
public class HelloWorldController {

  @GetMapping("/hello")
  public String getHello(Model model) {
    model.addAttribute("message", "Hello, World!");

    return "hello"; // HTML file name , because we are using thymeleaf
  }
  
  
}
