package com.tam.credit.card.pmnt.service;

import java.time.LocalDate;
import java.util.Date;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.tam.credit.card.pmnt.exception.CreditCardExpiredException;
import com.tam.credit.card.pmnt.exception.CreditLimitExceededException;
import com.tam.credit.card.pmnt.exception.CvvInvalidException;
import com.tam.credit.card.pmnt.exception.InvalidCardException;
import com.tam.credit.card.pmnt.model.CreditCard;
import com.tam.credit.card.pmnt.repository.CreditCardRepository;
import com.tam.credit.card.pmnt.util.CvvValidator;

@Service
@Component
public class CreditCardService {
	
	private CreditCardRepository cardRepo;
	private CvvValidator cvvValidator;
	
    public CreditCardService(CreditCardRepository cardRepo, CvvValidator cvvValidator) {
        this.cardRepo = cardRepo;
        this.cvvValidator = cvvValidator;
    }
	
	public boolean doLuhnCheck(String cardNmbr) {
		
		boolean result = false;
		
		int count = cardNmbr.length();
		int sum = 0;
		int temp = 0;
		
		for (int i=0; i < count; i++) {
			
			int value = 0;
			
			if (i%2 == 0) {
				temp = Integer.valueOf(cardNmbr.charAt(i)) * 2;
				
				if (temp >= 10) {
					value = 10 + temp % 10;
				}
				sum += value;
				value = 0;
				
			} else {
				sum += Integer.valueOf(cardNmbr.charAt(i));
			}
		}
		
		if (sum%10==0)
			 return true;
		else
			return false;
	}
	
	public boolean chargeCard(String cardNumber, Float amount) throws CreditLimitExceededException, 
						InvalidCardException, CreditCardExpiredException, CvvInvalidException {
		
		//check number of digits
		if (cardNumber.length() < 13 || cardNumber.length() > 16) {
			
			throw new InvalidCardException("Invalid Card");
			
		} else
		//check card number)
		if (doLuhnCheck(cardNumber)) {
			
			//fretrieve card and check its expiry date
			CreditCard cc = cardRepo.getByCardNumber(cardNumber);
			Date currDate = new Date();
			
			if (cc.getExpiryDate().before(currDate) || currDate.equals(currDate)) {
				
				throw new CreditCardExpiredException("Credit Card expired");
				
			} else {
				
				if (cvvValidator.isValidCvv(cc.getCvv())) {
		 
					float currBalance = cardRepo.getByCardNumber(cardNumber).getBalance();
					
					if ((currBalance + amount) < cardRepo.getByCardNumber(cardNumber).getCreditLimit()) {
						cardRepo.getByCardNumber(cardNumber).setBalance(currBalance + amount);
						return true;
						
					} else {
						
						throw new CreditLimitExceededException("Credit Limit Exceeded");
					}
				} else {
					
					throw new CvvInvalidException("Provided CVV is invalid");
				}
			} 
		} else {
			
			throw new InvalidCardException("Invalid Card");
		}
	}
	
	public boolean payCard(String cardNumber, Float amount) throws CreditLimitExceededException {
		 
		float currBalance = cardRepo.getByCardNumber(cardNumber).getBalance();
		
			cardRepo.getByCardNumber(cardNumber).setBalance(currBalance - amount);
			return true;
	}

}
