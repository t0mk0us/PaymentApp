package com.tam.credit.card.pmnt.service;

import com.tam.credit.card.pmnt.repository.CreditCardRepository;
import com.tam.credit.card.pmnt.repository.TransactionRepository;

public class TransactionService {
	
	private TransactionRepository transactionRepo;

	public TransactionService(TransactionRepository transactionRepo) {
		super();
		this.transactionRepo = transactionRepo;
	}
	


}
