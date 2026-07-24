package com.tam.credit.card.pmnt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.tam.credit.card.pmnt.model.CreditCard;
import com.tam.credit.card.pmnt.model.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<CreditCard, Long>, JpaSpecificationExecutor<CreditCard> {

	public List<Transaction> getByCardNumber(String cardNumber);
}
