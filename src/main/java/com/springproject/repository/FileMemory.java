package com.springproject.repository;

import com.springproject.model.BankAccount;

import java.util.List;
import java.util.Optional;

public class FileMemory implements AccountRepository{


    @Override
    public void save(BankAccount bankAccount) {
        //to save account in file memory we have to implement this method.

    }

    @Override
    public Optional<BankAccount> findById(String accountNumber) {
        return Optional.empty();
    }

    @Override
    public List<BankAccount> findAll() {
        return List.of();
    }

    @Override
    public List<BankAccount> searchBankAccount(String keywords) {
        return List.of();
    }

    @Override
    public Optional<BankAccount> findByEmail(String email) {
        return Optional.empty();
    }
}
