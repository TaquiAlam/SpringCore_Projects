package com.it.factory;


//Dependent Class
public class BlueDart implements ICouriers {
       
	@Override
	public String delivery(int oid) {
		return oid +"Order id is Ordered By Bluedart ";
	}
}
