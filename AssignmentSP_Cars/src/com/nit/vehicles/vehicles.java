package com.nit.vehicles;

public class vehicles {
  
	IEngine engine=null;
	public void setEngine(IEngine engine) {
		this.engine=engine;
	}
	
	public String GettingCost(double cost) {
		String Msg=engine.Costperliter(cost);
		return Msg;
	}
	
}
