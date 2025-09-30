package com.it.flipkart;

import com.it.factory.BlueDart;
import com.it.factory.DTDC;
import com.it.factory.Flipkart;
import com.it.factory.ICouriers;

public class FlipkartFactory {
  
//ye class isliye banai gai hai ki ham chahte hain ki sare object creation automatically ho..
	//matlb bs user ko ye btana hain ki kya shopping krna hain aur iska price aur ha mode of courier..
	
	
	public static Flipkart getInstance(String courierMedium) {
		//why Static?
		// becoz this function must be executed..
		ICouriers courier=null;
		
		if(courierMedium.equalsIgnoreCase("DTDC")) {
			courier= new DTDC();
		}else if(courierMedium.equalsIgnoreCase("BlueDart")) {
			courier=new BlueDart();
		}else {
			throw new IllegalArgumentException("Invelid courier type");
			
		}
		
		Flipkart fpkt=new Flipkart();
		fpkt.setDelievery(courier);
            return fpkt;		
		
	}
	
}
