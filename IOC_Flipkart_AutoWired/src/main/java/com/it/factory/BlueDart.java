package com.it.factory;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component("Bdrt")
@Lazy(true)
//Dependent Class
public class BlueDart implements ICouriers {
       
	@Override
	public String delivery(int oid) {
		return oid +"Order id is Ordered By Bluedart ";
	}
}
