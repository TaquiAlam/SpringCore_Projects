package com.nit.appconfig;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@Configuration
@ComponentScan(basePackages = {"com.it.factory"})
/*@PropertySource("com/nit/commons/info.properties")*/
@ImportResource("com/nit/XML/Application.xml")
public class AppConfig {

}
