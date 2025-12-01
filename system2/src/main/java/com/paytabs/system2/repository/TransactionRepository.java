package com.paytabs.system2.repository;

import com.paytabs.system2.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByCardNumberOrderByTimestampDesc(String cardNumber);
    List<Transaction> findAllByOrderByTimestampDesc();
}



