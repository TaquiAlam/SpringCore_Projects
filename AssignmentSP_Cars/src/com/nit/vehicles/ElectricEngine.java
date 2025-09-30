package com.nit.vehicles;

public class ElectricEngine implements IEngine{
	@Override
  public String Costperliter(double cost) {
	 final double CostofElectric=cost;
	 return CostofElectric + "is the present Cost of Diseal per Unit.";
  }
}