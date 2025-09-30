package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbeans.WishMessageGenerator;


public class AutowriteTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Creation of IOC container ..
        AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
        //Get target Spring Bean Class obj ref
        WishMessageGenerator generator=ctx.getBean("wmg",WishMessageGenerator.class);
        //invoke b.logic
        String msg=generator.generateMessage(" Engr.Mohammad Taqui Alam ");
        //Display the Result
        System.out.println("Result is :" + msg);
        //close ioc
        ctx.close();
	}

}
