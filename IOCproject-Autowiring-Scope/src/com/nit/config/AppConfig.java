package com.nit.config;
import java.time.LocalTime;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.nit.IOC_StandaloneClasses.printer;


@Configuration
@ComponentScan(basePackages={"com.nit.sbeans","com.nit.IOC_StandaloneClasses"})

public class AppConfig {
	@Bean(name="itime")
     public  LocalTime createLtime() {
		
    	 return LocalTime.now(); 
    	 
     }
	@Bean("ptr11")
public static printer getInst() {
	return printer.getInstance();
}
   @Bean("ptr22")
public static printer getInst1() {
	return printer.getInstance();
}
    @Bean("wmgs")
    public int justBean1() {
    	System.out.println("Checking Bean in App Cinfig");
    	return 0;
    }

}
