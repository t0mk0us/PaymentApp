package com.tam.credit.card.pmnt.model;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes.Type;
import com.tam.credit.card.pmnt.enums.TransactionType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Component
@Table(name = "TRANSACTION")
public class Transaction {
	
	@Id
	@Type(name = "org.hibernate.type.TextType", value = String.class)
	@GeneratedValue
	@Column(name = "id")
	private Long ID;
	
	@Column(name = "card_id")
	private Long cardId;
	
	@Column(name = "transaction_type")
	private TransactionType transactionType;	
	
	@Column(name = "amount")
	private Float amount;
	
	@Column(name = "transaction_date")
	private Date transactionDate;
	
	@Column(name = "point_of_sales")
	private String pos;

}
