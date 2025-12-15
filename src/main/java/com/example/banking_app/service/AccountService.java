package com.example.banking_app.service;

import java.util.List;

import com.example.banking_app.dto.AccountDto;


public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);
    
    AccountDto getAccountById(Long id);
   
    AccountDto deposit(Long id, double amount);
   
    AccountDto withdraw(Long id, double amount);
   
    List<AccountDto>getAllAccounts();

    void deleteAccount(Long id);

    AccountDto transfer(Long fromAccountId, Long toAccountId, double amount);

}
