package com.nit.sbeans;

import org.springframework.stereotype.Component;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;

 @Component("wmg")
// @Scope("prototype")

public class WishMessageGenerator {
	 public WishMessageGenerator() {
		 System.out.println("I am Working");
	 }
	 @Autowired
	 public LocalTime lt;//Has-A proprty
              
	 public String generateMessage(String user) {
		 int hour=lt.getHour();//Hour
		 
		 if(hour<12) {
			 return "Good Morning :" + user;
			 
		 }else if(hour<16) {
			 return "Good AfterNoon :" + user;
			 
		 }else if(hour<20) {
			 return "Good Evening :" + user;
		 }else {
			 return "Good Night :" + user;
			 
		 }
	 }
	
}
