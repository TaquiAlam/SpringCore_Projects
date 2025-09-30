package com.nit.vehicles;

public class DisealEngiine implements IEngine{
	@Override
  public String Costperliter(double cost) {
	 final double CostofDiseal=cost;
	 
	 return CostofDiseal + "is the present Cost of Diseal per Liter.";
  }
}
