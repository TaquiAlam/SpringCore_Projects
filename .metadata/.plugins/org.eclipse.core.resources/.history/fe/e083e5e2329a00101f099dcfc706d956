package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.AppConfig.AppConfig;
import com.nit.PropretiesFile.personalInfo;

public class ValurFinder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
             AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
       // when we print obj refrence variable "toString method " call automatically..     
		personalInfo pinf=ctx.getBean("pinfo",personalInfo.class);
		
		System.out.println(pinf);
		
		ctx.close();
	}

}
