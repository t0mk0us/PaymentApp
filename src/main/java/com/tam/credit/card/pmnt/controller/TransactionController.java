package com.tam.credit.card.pmnt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import com.tam.credit.card.pmnt.service.CreditCardService;
import com.tam.credit.card.pmnt.service.TransactionService;

public class TransactionController {

	@Autowired
	TransactionService transactionService;
	
}
