package com.mobileCafe.controller;

import com.mobileCafe.model.Order;
import com.mobileCafe.model.Seller;
import com.mobileCafe.model.Transaction;
import com.mobileCafe.service.SellerService;
import com.mobileCafe.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/transactions")
public class TransactionController {

        private final TransactionService transactionService;
        private final SellerService sellerService;

        @PostMapping
        public ResponseEntity<Transaction> createTransaction(@RequestBody Order order) {
            Transaction transaction = transactionService.createTransaction(order);
            return ResponseEntity.ok(transaction);
        }

        @GetMapping("/seller")
        public ResponseEntity<List<Transaction>> getTransactionBySeller(
                @RequestHeader("Authorization") String jwt) throws Exception {
            Seller seller=sellerService.getSellerProfile(jwt);

            List<Transaction> transactions = transactionService.getTransactionBySeller(seller);
            return ResponseEntity.ok(transactions);
        }

        @GetMapping
        public ResponseEntity<List<Transaction>> getAllTransactions() {
            List<Transaction> transactions = transactionService.getAllTransactions();
            return ResponseEntity.ok(transactions);
        }
}
