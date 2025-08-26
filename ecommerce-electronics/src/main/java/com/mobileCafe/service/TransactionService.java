package com.mobileCafe.service;

import com.mobileCafe.model.Order;
import com.mobileCafe.model.Seller;
import com.mobileCafe.model.Transaction;


import java.util.List;

public interface TransactionService {
    Transaction createTransaction(Order order);
    List<Transaction> getTransactionBySeller(Seller seller);
    List<Transaction>getAllTransactions();
}
