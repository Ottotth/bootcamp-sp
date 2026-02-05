package com.bootcamp.demo.demo_restful_api.controller;


import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import com.bootcamp.demo.demo_restful_api.model.NameBox;
import com.bootcamp.demo.demo_restful_api.model.Database;
import org.springframework.web.bind.annotation.GetMapping;



// RESTFUL API Controller
// 1. ADD - Postmapping
// 2. GET - Getmapping
// 3. DELETE - Deletemapping
// 4. PUT - Refresh/Replace the whole resource by id
// 5. PATCH - Update 

@ResponseBody
@Controller
public class NameController {

  @PostMapping(value = "/name")
  public String addName(@RequestBody NameBox name) {
    Database.names.add(name.getName());
    return name.getName() + " added to the list.";
  }

  @GetMapping(value = "/name")
  public String getNameByIndex(@RequestParam Integer index) {
    return Database.names.get(index);
  }

  @GetMapping(value = "/names")
  public List<String> allname() {
      return Database.names;
  }
  
}
