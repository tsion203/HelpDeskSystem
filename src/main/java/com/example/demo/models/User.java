package com.example.demo.models;


public class User {

private String FisrtName;
  private String LastName;
  private String Email;
  private String Password;
  
  public User() {
    System.out.println("User initialized");
  }

  //Parameterized constructor
  public User(String fisrtName, String lastName, String email, String password) {
    this.FisrtName = fisrtName;
    this.LastName = lastName;
    this.Email = email;
    this.Password = password; 
  }

  //Getters and Setters
  public String getFirstName() {
    return FisrtName;
  }
  public void setFirstName(String fisrtName) {
    this.FisrtName = fisrtName;
  }

  public String getLastName() {
    return LastName;
  }
  public void setLastName(String lastName) {
    this.LastName = lastName;
  }

   public String getEmail() {
    return Email;
  }
  public void setEmail(String fisrtName) {
    this.FisrtName = fisrtName;
  }
  
  public void getPassword(){
    return Password;
  }
  public void setPassword(){
    this.Password = password; 
  }
}
