package com.demo.child2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Child2Controller {
 @GetMapping("/child2/hello")
 public String hello() {
  return "Hello from Child Service 2";
 }
}