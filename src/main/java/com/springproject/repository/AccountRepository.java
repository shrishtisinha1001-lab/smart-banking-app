package com.springproject.repository;

import com.springproject.model.BankAccount;

import java.util.List;
import java.util.Optional;

public interface AccountRepository {
    void save(BankAccount bankAccount);

    Optional<BankAccount> findById(String accountNumber);

    List<BankAccount> findAll();

    List<BankAccount> searchBankAccount(String keywords);

    Optional<BankAccount> findByEmail(String email);
}
