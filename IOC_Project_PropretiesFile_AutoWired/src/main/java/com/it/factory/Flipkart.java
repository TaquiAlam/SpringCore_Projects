package com.it.factory;

import java.util.Arrays;
import java.util.Random;

//Target Class 
public class Flipkart {

	ICouriers courier=null;
	
	public void setDelievery(ICouriers courier) {
		this.courier=courier;
	}
	
	public String Shopping(String items[], double prices[] ) {
		//Calculate Bills...
		double totalBills=0.0;
		for(double p: prices) {
			totalBills+=p;
		}
			//Use dependent 
			int oid=new Random().nextInt(3000);
			String msg=courier.delivery(oid);
			
			
			return Arrays.toString(items)+ "are purchased having price " + Arrays.toString(prices)+ "bill Amount :-" + totalBills +"..." +  msg;
		
	}
	
}
