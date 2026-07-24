package com.tam.credit.card.pmnt.model;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Component
@Table(name = "AMERICAN_EXPRESS")
public class AmericanExpressCard extends CreditCard {
	
	public AmericanExpressCard(Date exDate, String cvv, String cardNmbr, String cardHolder) {
		super(cardNmbr, exDate, cvv, cardHolder);
		// TODO Auto-generated constructor stub
		this.cardNumber = cardNmbr;
	}

	private String cardNumber;

	public String getCardNumber() {
		return cardNumber;
	}

	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}	
}
