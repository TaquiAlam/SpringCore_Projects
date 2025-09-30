package com.it.factory;

import java.util.Arrays;


import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component("fpkt")

//Target Class 
public class Flipkart {
    @Autowired
//    @Qualifier("dtdc")
//    @Qualifier("${courier.if}")
  //  @Qualifier("@Value("${courier.id})
    //All the combinations of qualifier are wasted beacuse @Qualifier("") need String Value..
   // hence we use Alias Name for All Dependent Objects ...using XML files
    @Qualifier("shipper")
	ICouriers courier;
	
	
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
