package com.bootcamp.demo.demo_restful_api.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@ResponseBody
public class CatController {
  private List<Cat> cats = new ArrayList<>(); //Data Store
  private HashMap<Integer, Cat> catMap = new HashMap<>();

  // name
  // return Cat Obj
  @GetMapping(value = "/cat")
  public String createCat(@RequestParam String name,
      @RequestParam Integer age) {
    Cat cat = new Cat(name, age);
    cats.add(cat);
    catMap.put(cat.getId(), cat);
    return cat.getName() + " added to the list.";
  }

  @GetMapping(value = "/catarg")
  public Cat[] catArg() {
    Cat cat = new Cat("Whiskers", 3);
    Cat cat2 = new Cat("Mittens", 5);
    Cat cat3 = new Cat("Shadow", 2);
    return new Cat[] {cat, cat2, cat3};
  }

  @GetMapping(value = "/deletecat")
  public String deleteCat() {
    if (cats.isEmpty()) {
      return "No cats to delete.";
    }
    Cat removedCat = cats.remove(cats.size() - 1);
    catMap.remove(removedCat.getId());
    return removedCat.getName() + " has been removed from the list.";
  }

  @GetMapping("/catsmap")
  public HashMap<Integer, Cat> catMap() {
    return catMap;
  }


  @GetMapping(value = "catslist")
  public List<Cat> catList() {
    return cats;
  }


  @Getter
  @Setter
  @ToString
  public class Cat {
    private String name;
    private Integer age;
    private Integer id;

    public Cat(String name, Integer age) {
      this.id = cats.size() + 1;
      this.name = name;
      this.age = age;
    }

  }
}
