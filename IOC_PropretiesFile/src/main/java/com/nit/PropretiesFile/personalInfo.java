package com.nit.PropretiesFile;
import  org.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("pinfo")
public class personalInfo {

	
	@Value("${per.id}")
	private int id;
	@Value("${per.name}")
	private String name;
	@Value("${per.job}")
	private String job;
	
	@Value("Hydrabad")
	private String adr;
	
	@Value("${os.name}")
	private String osName;
	@Value("${os.version}")
	private String osVersion;
	@Override
	public String toString() {
		return "personalInfo [id=" + id + ", name=" + name + ", job=" + job + ", adr=" + adr + ", osName=" + osName
				+ ", osVersion=" + osVersion + "]";
	}
	
	
	
}
