package com.tam.credit.card.pmnt.model;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes.Type;
import com.tam.credit.card.pmnt.enums.CreditCardType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Component
@Table(name = "CREDIT_CARD")
public class CreditCard {
	
	@Id
	@Type(name = "org.hibernate.type.TextType", value = String.class)
	@GeneratedValue
	@Column(name = "id")
	private Long ID;
	
	@Column(name = "expiry_date")
	private Date expiryDate;	
	
	//@Column(name = "cvv")
	private transient String Cvv;
	
	@Column(name = "card_holder")
	private String cardHolder;
	
	/*
	 * @Column(name = "card_number") private String cardNumber;
	 */
	
	@Column(name = "card_type")
	private CreditCardType cardType;
	
	@Column(name = "balance")
	private Float balance;
	
	@Column(name = "credit_limit")
	private Float creditLimit;
	
	public CreditCard(String cardNumber, Date exDate, String cvv, String holder) {
		
		this.expiryDate = exDate;
		this.Cvv = cvv;
		this.cardHolder = holder;
	}

	public Date getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getCvv() {
		return Cvv;
	}

	public void setCvv(String cvv) {
		Cvv = cvv;
	}

	public String getCardHolder() {
		return cardHolder;
	}

	public void setCardHolder(String cardHolder) {
		this.cardHolder = cardHolder;
	}

	/*
	 * public String getCardNumber() { return cardNumber; }
	 * 
	 * public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber;
	 * }
	 */
	
	public boolean isVisa() {
		
		return (cardType == CreditCardType.VISA);
	}

	public CreditCardType getCardType() {
		return cardType;
	}

	public void setCardType(CreditCardType cardType) {
		this.cardType = cardType;
	}

	public Float getBalance() {
		return balance;
	}

	public void setBalance(Float balance) {
		this.balance = balance;
	}

	public Long getID() {
		return ID;
	}

	public void setID(Long iD) {
		ID = iD;
	}

	public Float getCreditLimit() {
		return creditLimit;
	}

	public void setCreditLimit(Float creditLimit) {
		this.creditLimit = creditLimit;
	}
}
