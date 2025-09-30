package com.nit.IOC_StandaloneClasses;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component("print")
public class printer {
     private static printer instance;//instance variable to store ref ..
//  Why constructor is private? .
     
     //ans:we are try to made class as singleton class ..for stopping more than one object we have to restrict constructor for making one or more objects..
     
	private printer() {
		System.out.println("I am in Printer class ");  
	}
	@Bean("wg")
	public int justBean() {
		System.out.println("Checking Beans");
		return 0;
	}
	//Static factory having Singleton logic
	
	//This is static factory method for checking the objects is created or not ..
	public static printer getInstance(){
		if(instance==null) {
			instance=new printer();
		}
		return instance;
	}
	
	//b.logic
	public void print(String data) {
		System.out.println(data);
	}

}
