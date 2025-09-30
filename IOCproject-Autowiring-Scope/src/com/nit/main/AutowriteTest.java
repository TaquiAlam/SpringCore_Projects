package com.nit.main;

import java.time.LocalTime;
import java.util.Arrays;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.IOC_StandaloneClasses.printer;
import com.nit.config.AppConfig;
import com.nit.sbeans.WishMessageGenerator;


public class AutowriteTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  //Creation of IOC container ..
		AnnotationConfigApplicationContext ctx=new
		  AnnotationConfigApplicationContext(AppConfig.class); //Get target Spring BeanClass obj ref
			/*WishMessageGenerator generator=ctx.getBean("wmg",WishMessageGenerator.class); //invoke b.logic
			  String msg=generator.generateMessage("Mohammad Taqui Alam"); //Display the result
			 System.out.println("Result is :" + msg); //close ioc ctx.close();
			*/			 
			System.out.println("Checking Default Singlton Class ");
			
			//we know that @scope is default is singleton class,not scope is their hence singeltone scope..
			 
			
					WishMessageGenerator generator2=ctx.getBean("wmg",WishMessageGenerator.class);
					WishMessageGenerator generator3=ctx.getBean("wmg",WishMessageGenerator.class);
					System.out.println("WishMEssage1== WisgMessage2?"+ "..." +(generator2==generator3) + "..." + (generator2.hashCode() +" "+ (generator3.hashCode())));
					
					System.out.println("Checking Default Singlton Class of pre defined class ");
					 LocalTime lt1=ctx.getBean("itime",LocalTime.class);
					 LocalTime lt2=ctx.getBean("itime",LocalTime.class);
						System.out.println("localTime1== LocalTime2?"+ "..." +(lt1==lt2) + "..." + (lt1.hashCode() +" "+ (lt2.hashCode())));
						
			        System.out.println("All beans Count Ids"+ ctx.getBeanDefinitionCount());
			        System.out.println("All beans ids::-> "+ Arrays.toString(ctx.getBeanDefinitionNames()));
			        
			        System.out.println("Checking Printer Class after making it Spring bean");
			        
			        printer ptr1=ctx.getBean("print",printer.class);
			        printer ptr2=ctx.getBean("print",printer.class);
					System.out.println("printer1== printer2?"+ "..." +(ptr1==ptr2) + "..." + (ptr1.hashCode() +" "+ (ptr2.hashCode())));
			//Exception in thread "main" org.springframework.beans.factory.NoSuchBeanDefinitionException: No bean named 'print' available
			        //Dekh bhai jb ye code run hoga to error aaega QQQQQQ?
					//Q ki isko pta nhi printer class IOC mai load hai matlab Appconfig dependent class scan nhi kr rhi..
					// hence we use Component Scan..
					
					
					System.out.println("Creating Static factory methods for making obj in deoendent class(App config)");
					
					//
					printer ptrx=ctx.getBean("ptr11",printer.class);
					printer ptrxx=ctx.getBean("ptr22",printer.class);
					System.out.println("printer1== printer2?"+ "..." +(ptrx    ==ptrxx) + "..." + (ptrx.hashCode() +" "+ (ptrxx.hashCode())));
			
					//Dekh bhai hamne jab pehli baar "print" class ka object banaya to vo asl maio pehele hi @component se default constructor ka use krke usne ek alag obj bna liya tha ..
					//fir jab hamne "pr1" and "pr2" se call kiya aur object banaya to fir vo static method se new object ki creqtion hui..jisme dono ke hash code same the..Matlb yahn singelton ka violation ho rha hai..
					 
				 
				   ctx.close();
		
	}

}
