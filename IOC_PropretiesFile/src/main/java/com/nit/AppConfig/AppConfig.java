package com.nit.AppConfig;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@Configuration
@ComponentScan(basePackages="{com.nit.PropretiesFile}")
@PropertySource("com/nit/Propreties/info.properties")
public class AppConfig {

}
