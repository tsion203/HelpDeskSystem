package com.example.demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.User;

/**
 * Access modifers in java: private, protected, package, public
 * 
 */
@RestController
public class UserController {
  

  @GetMapping("/user")
  private void displayFullName(User user) {
    System.out.println("Full Name: " + user.getFirstName() + " " + user.getLastName());
  }

  // Overloaded method
  private void displayFullName(User user, String title) {
    System.out.println(title + " " + user.getFirstName() + " " + user.getLastName());
  }

}
