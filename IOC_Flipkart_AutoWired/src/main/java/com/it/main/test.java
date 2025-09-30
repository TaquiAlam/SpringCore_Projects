package com.it.main;

import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.it.factory.DTDC;
import com.it.factory.Flipkart;

import com.nit.appconfig.AppConfig;

public class test {

	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		
		Flipkart kpt=ctx.getBean("fpkt",Flipkart.class);
		
          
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
        String msg= kpt.Shopping(ItemPurchased, CostPerItems);
         System.out.println(msg);
      
        
          System.out.println();
        
        
        
	}

}
