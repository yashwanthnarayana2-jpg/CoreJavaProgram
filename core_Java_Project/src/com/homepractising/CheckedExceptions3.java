package com.homepractising;

import com.homepractising.CException;
import com.homepractising.CustomizeException;

public class CheckedExceptions3 {

	 
	public static void main(String[] args) throws CException {
	 try {
		 throw new CException();
	 }
	 catch(CustomizeException ce) {
		 System.out.println("customize caught");
	 }
	  
	 catch(Exception e) {
		 System.out.println("customize 2");
	 }
	 finally {
		 System.out.println();
		 
	 }
	}

}
