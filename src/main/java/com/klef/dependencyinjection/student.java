package com.klef.dependencyinjection;

public class student {
 
 private int regNo;
 private String name;
 private double percentage;
 
 public student()
 {
  System.out.println("student default Constructor");
 }
 
// public int getRegNo() {
//  return regNo;
// }
 public void setRegNo(int regNo) {
  this.regNo = regNo;
 }
// public String getName() {
//  return name;
// }
 public void setName(String name) {
  this.name = name;
 }
 
 
 
 public void setPercentage(double percentage) {
  this.percentage = percentage;
 }

 public void displayInfo()
 {
  System.out.println("Inside displayInfo()");
  System.out.println("Register No : "+regNo);
  System.out.println("Name : "+name);
  System.out.println("Percentage :"+percentage);
 }

}