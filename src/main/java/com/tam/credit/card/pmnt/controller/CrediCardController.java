package com.tam.credit.card.pmnt.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.ErrorResponseException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.tam.credit.card.pmnt.exception.CreditCardExpiredException;
import com.tam.credit.card.pmnt.exception.CreditLimitExceededException;
import com.tam.credit.card.pmnt.exception.CvvInvalidException;
import com.tam.credit.card.pmnt.exception.InvalidCardException;
import com.tam.credit.card.pmnt.model.CreditCard;
import com.tam.credit.card.pmnt.service.CreditCardService;

public class CrediCardController {
	
	@Autowired
	CreditCardService cardService;
	@Qualifier("cardService")
	
    @PostMapping("/checkCard/{cardNumber}")
	@CrossOrigin(origins = "http://localhost:3015")
    //public ResponseEntity<CreditCard> CheckCreditCard(@RequestParam("cardNumber") String cardNumber ) {
	public boolean CheckCreditCard(@RequestParam("cardNumber") String cardNumber ) {
    	//log.info("Lister tous les comptes existantes dans " + nomTableLookup);
    	return cardService.doLuhnCheck(cardNumber);
    }
	
    @PostMapping("/debit/{cardNumber}/{amount}")
	@CrossOrigin(origins = "http://localhost:3015")
    //public ResponseEntity<CreditCard> CheckCreditCard(@RequestParam("cardNumber") String cardNumber ) {
	public boolean chargeCard(@RequestParam("cardNumber") String cardNumber, @RequestParam("amount") Float amount ) throws CreditLimitExceededException, InvalidCardException, 
				CreditCardExpiredException, CvvInvalidException {
    	//log.info("Lister tous les comptes existantes dans " + nomTableLookup);
    	return cardService.chargeCard(cardNumber, amount);
    }
    
    @PostMapping("/credit/{cardNumber}/{amount}")
	@CrossOrigin(origins = "http://localhost:3015")
    //public ResponseEntity<CreditCard> CheckCreditCard(@RequestParam("cardNumber") String cardNumber ) {
	public boolean payCard(@RequestParam("cardNumber") String cardNumber, @RequestParam("amount") Float amount ) throws CreditLimitExceededException {
    	//log.info("Lister tous les comptes existantes dans " + nomTableLookup);
    	return cardService.payCard(cardNumber, amount);
    }
	
    // Controller specific exception handler, not central like @ControllerAdvice
    @ExceptionHandler(InvalidCardException.class)
    @ResponseStatus(HttpStatus.NOT_ACCEPTABLE)
    public String invalidCardExceptionHandler(InvalidCardException ex) {
        return ex.getMessage(); // example	
    }
    
    @ExceptionHandler({InvalidCardException.class, CreditLimitExceededException.class, CreditCardExpiredException.class})
    public ResponseEntity<ErrorResponse> erreurModification(Exception ex, WebRequest request) {   	
    	ErrorResponse err = new ErrorResponseException(HttpStatus.BAD_REQUEST);
    	err.getHeaders().getDate();
    	//err.getError().setMessage(ex.getCause().getCause().getMessage());
    	//err.getError().setTimestamp((new Date()).getTime());
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
    }
    
}
