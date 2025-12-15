package com.example.banking_app.mapper;

import com.example.banking_app.dto.AccountDto;
import com.example.banking_app.entity.Account;

public class AccountMapper {

      public static Account mapToAccount(AccountDto dto) {
        return Account.builder()
                .id(dto.getId())
                .accountHolderName(dto.getAccountHolderName())
                .balance(dto.getBalance())
                .build();
    }
    public static AccountDto mapToAccountDto(Account account){
        AccountDto accountDto = new AccountDto(
            account.getId(),
            account.getAccountHolderName(),
            account.getBalance()
        );
        return accountDto;
    
    }
}
