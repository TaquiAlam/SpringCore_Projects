package com.nit.Test;

import com.nit.vehicles.vehicles;
import com.nit.factory.vehiclefactory;
public class testvehicle{
public static void main(String[] args) {
	
	
   vehicles engn=vehiclefactory.getInstance("petrol");
     
       String msg=engn.GettingCost(90.0);
       
       System.out.println(msg);
         
}
}
