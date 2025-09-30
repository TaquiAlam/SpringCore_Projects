package com.nit.AppConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

@Configuration
//Step 4:-Loads the Confuguration file and make yhe Spring Bean  object.
//Step 5:-No @Component File Fopund
public class AppConfig {
// Step 6:-Looks @Bean Method in App Config obj..and finds one method  
//	Step7:- IOC Container Searches for Singelton Scope Spriing Bean as @Bean Meethod ,It CCreates Object by Calling @bean Method 
//	Step 8:-it creates Objects of ResourceBundelMessageSource(A "messageSource" bean fixed id)##See in copy lecture 27
	
	@Bean(name="messageSource")//Fixed ID
	public ResourceBundleMessageSource createRDBMS() {
         ResourceBundleMessageSource rbms=new ResourceBundleMessageSource();
//   Step 9:- keep the Singeltone Scope in Internal Cache of IOC container
         rbms.setBasename("com/nit/commons/App");
         return rbms;
	}
}

