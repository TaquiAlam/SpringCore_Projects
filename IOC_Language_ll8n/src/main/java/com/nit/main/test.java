package com.nit.main;

import java.util.Locale;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.AppConfig.AppConfig;

public class test {
//Step1:- Run the Applicatioon..
//sTEP 2:-	Main method
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//	sTEP3:-	MaKING ioc cONTAINER AS APP  cONFIG
        AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
//        sTEP4:- maKING lOCALE OBJECT AND PUT the value..
        Locale locales=new Locale("ar","UAE");
        
        String Msg=ctx.getMessage /*Step 10:- Call getMessage*/("nit.Name",new String[] {},"erroe",locales);
//      Step 11:-   ctx.getMessage method internally calling ctx,getBean method having fixed bean id "messageSource" in that process it gets propreties file name that is "com nit commons App from the object..
//      Step 12:-Collects the given key and given locale object data from ctx.getMessage(  method(key-->Name.msg  locale obj-->hi IN 
        String Msg2=ctx.getMessage("nit.Address",new String[] {},"error2",locales);
        String Msg3=ctx.getMessage("nit.FavFood",new String[] {},"fooditem",locales);
        
        System.out.println(Msg + " " + Msg2 + " " + Msg3);
    	ctx.close();
	}

	

}
