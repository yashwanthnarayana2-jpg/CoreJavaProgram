package com.homepractising;

public class CustomizeException extends Exception {
	public CustomizeException(String s) {
		super(s);
	}
	public CustomizeException() {
		
	}
  
}

class CException extends CustomizeException {
	public CException(String s) {
		 super(s);
	} 
	public CException() {
		
	} 

}