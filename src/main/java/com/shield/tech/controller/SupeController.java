package com.shield.tech.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//@Controller
@RestController
public class SupeController 
{
  @GetMapping("/get")
  public String welcome()
  {
	  return "Vanakkam Da Mapla!";
  }
}
