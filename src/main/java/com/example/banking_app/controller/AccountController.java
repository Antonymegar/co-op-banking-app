package com.example.banking_app.controller;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.banking_app.dto.AccountDto;
import com.example.banking_app.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
   
   private static final Logger log = LoggerFactory.getLogger(AccountController.class);
   private AccountService accountService;

   public AccountController(AccountService accountService) {
    this.accountService = accountService;
   }
   
   @PostMapping
   public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto){
        log.info("Creating new account for holder={}", accountDto.getAccountHolderName());
        AccountDto created = accountService.createAccount(accountDto);
        log.info("Account created with id={}", created.getId());

      return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
   }

   @GetMapping("/{id}")
   public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id){
     log.info("Fetching account with id={}", id);    
     AccountDto accountDto = accountService.getAccountById(id);
     return ResponseEntity.ok(accountDto);

   }
   @PutMapping("/{id}/deposit")
   public ResponseEntity<AccountDto> deposit(@PathVariable Long id,@RequestBody Map<String,Double> request){
    Double amount = request.get("amount");
     
    AccountDto accountDto = accountService.deposit(id, amount);
    log.info("Deposit completed. New balance={}", accountDto.getBalance());

    return ResponseEntity.ok(accountDto);

   }

   @PutMapping("/{id}/withdraw")
   public ResponseEntity<AccountDto>withdraw(@PathVariable Long id ,@RequestBody Map<String, Double> request){
      double amount = request.get("amount");
      AccountDto accountDto= accountService.withdraw(id, amount);
      log.info("Withdrawal completed. New balance={}", accountDto.getBalance());
      return ResponseEntity.ok(accountDto);
   }
   @GetMapping
   public ResponseEntity<List<AccountDto>> getAllAccounts(){
      List<AccountDto> accounts = accountService.getAllAccounts();
      log.info("Total accounts found={}", accounts.size());
      return ResponseEntity.ok(accounts);
   }

   
   @DeleteMapping("/{id}")
   public ResponseEntity<String>deleteAccount(@PathVariable Long id){
      log.info("Deleting account with id={}", id);
      accountService.deleteAccount(id);
      log.info("Account deleted successfully id={}", id);
      return ResponseEntity.ok("Account is deleted Successfully");
   }


    @PostMapping("/{fromAccountId}/transfer/{toAccountId}")
    public ResponseEntity<AccountDto> transfer(
            @PathVariable Long fromAccountId,
            @PathVariable Long toAccountId,
            @RequestBody Map<String, Double> request) {

         double amount = request.get("amount");
         log.info("Transferring amount: " + amount + " from account id: " + fromAccountId + " to account id: " + toAccountId);
         AccountDto fromAccountDto = accountService.transfer(fromAccountId, toAccountId, amount);
         return ResponseEntity.ok(fromAccountDto);
      }

   }
