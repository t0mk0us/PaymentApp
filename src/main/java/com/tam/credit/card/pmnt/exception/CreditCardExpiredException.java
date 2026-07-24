package com.tam.credit.card.pmnt.exception;

public class CreditCardExpiredException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	//private String message;
	
	public CreditCardExpiredException() {
		
	};
	
	public CreditCardExpiredException(String message) {
		
		super(message);
	};
}
