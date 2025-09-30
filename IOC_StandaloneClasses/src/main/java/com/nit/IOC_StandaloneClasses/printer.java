package com.nit.IOC_StandaloneClasses;

public class printer {
     private static printer instance;//instance variable to store ref ..
//  Why constructor is private? .
     
     //ans:we are try to made class as singleton class ..for stopping more than one object we have to restrict constructor for making one or more objects..
     
	private printer() {
		System.out.print(" o args constructor ");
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
