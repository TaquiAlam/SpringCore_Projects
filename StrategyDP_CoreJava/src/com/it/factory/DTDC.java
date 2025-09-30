package com.it.factory;


//Dependent Class
public class DTDC implements ICouriers{
	
   @Override
   public String delivery (int oid) {
	   return oid + "order  id ordered by DTDC";
   }
   
   
}
