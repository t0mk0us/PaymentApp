package com.tam.credit.card.pmnt.exception;

public class CvvInvalidException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	//private String message;
	
	public CvvInvalidException() {
		
	};
	
	public CvvInvalidException(String message) {
		
		super(message);
	};
}
