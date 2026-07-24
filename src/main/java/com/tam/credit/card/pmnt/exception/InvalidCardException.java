package com.tam.credit.card.pmnt.exception;

public class InvalidCardException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	//private String message;
	
	public InvalidCardException() {
		
	};
	
	public InvalidCardException(String message) {
		
		super(message);
	};
}
