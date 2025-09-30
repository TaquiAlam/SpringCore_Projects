package com.it.main;

import java.util.Scanner;

import com.it.factory.Flipkart;
import com.it.flipkart.FlipkartFactory;

public class test {

	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter your Courier partner:- ");
	    String	CourierPartner=Sc.next();
        Flipkart fpkt=FlipkartFactory.getInstance(CourierPartner);//Dekh bhai yhn confusion mat palna ki 
        //flipkart type mai flipkartfactory ka object hain..nhi blki FlipkartFactory.getInstance flipkart obj 
        //hi return kr rha hain..
         System.out.println("Enter Number of products :-");
         int products=Sc.nextInt();
         String[] ItemPurchased=new String[products];
         double[] CostPerItems=new double[products];
         System.out.println("Enter your Products");
         for(int i=0;i<products;i++) {
        	 System.out.print("product Name:=");
        	 ItemPurchased[i]=Sc.next();
        	 System.out.print("Price:=");
        	 CostPerItems[i]=Sc.nextDouble();
         }
         
         
        String Msg= fpkt.Shopping(ItemPurchased,CostPerItems);
        
          System.out.println(Msg);
        
        
        
	}

}
