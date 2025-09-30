package com.it.factory;

import org.springframework.stereotype.Component;

@Component("dtdc")
//Dependent Class
public class DTDC implements ICouriers{
	
   @Override
   public String delivery (int oid) {
	   return oid + "order  id ordered by DTDC";
   }
   
   
}
