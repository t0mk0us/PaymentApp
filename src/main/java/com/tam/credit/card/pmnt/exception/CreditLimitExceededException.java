package com.tam.credit.card.pmnt.exception;

public class CreditLimitExceededException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	//private String message;
	
	public CreditLimitExceededException() {
		
	};
	
	public CreditLimitExceededException(String message) {
		
		super(message);
	};
}
