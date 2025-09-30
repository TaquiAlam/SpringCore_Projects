package com.nit.main;
import com.nit.IOC_StandaloneClasses.*;

public class mains {

	public static void main(String[] args) {
		 
		//trying to create first object...due to constructor is private ,we have to create by getInstance mathod
		printer printers=printer.getInstance();
		//trying to create first object...due to constructor is private ,we have to create by getInstance mathod

		printer printers2=printer.getInstance();
		//Results only one time contructor is run ...and hash code is equals to others ..
		System.out.println("printers==printers2?"+ " " + (printers==printers2));
		
		System.out.println("HashCodes" +"..." + printers.hashCode() +"..."+ printers.hashCode());
		
		
	}

}
