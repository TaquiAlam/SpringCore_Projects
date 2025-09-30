package com.nit.vehicles;

public class petrolEngine implements IEngine{
               @Override
	     public String Costperliter(double cost) {
	    	 final double CostofPetrol =cost;
	    			 
	    	 return CostofPetrol + "is the present cost of petrol per Liter ";
	     }
}
