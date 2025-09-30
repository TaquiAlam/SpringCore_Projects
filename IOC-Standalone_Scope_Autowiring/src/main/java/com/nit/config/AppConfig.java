package com.nit.config;
import java.time.LocalTime;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan(basePackages="com.nit.sbeans")

public class AppConfig {
	@Bean(name="itime")
     public  LocalTime createLtime() {
		
    	 return LocalTime.now(); 
    	 
     }
}
