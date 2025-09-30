package com.nit.factory;

import com.nit.vehicles.DisealEngiine;
import com.nit.vehicles.ElectricEngine;
import com.nit.vehicles.IEngine;
import com.nit.vehicles.petrolEngine;
import com.nit.vehicles.vehicles;

public class vehiclefactory {
	    
      public static vehicles getInstance(String engine) {
    	IEngine engn=null;
    	  if(engine.equalsIgnoreCase("petrol")) {
    		  engn=new petrolEngine();
    	  }else if(engine.equalsIgnoreCase("Diseal")) {
    		  engn=new DisealEngiine();
    	  }else if(engine.equalsIgnoreCase("Electric")) {
    		  engn=new ElectricEngine();
    	  }else {
    		  throw new IllegalArgumentException("Invalid Engine Entered");
    	  }
    	  vehicles vc=new vehicles();
    	  vc.setEngine(engn);
    	  return vc;
    	  
      }
}
