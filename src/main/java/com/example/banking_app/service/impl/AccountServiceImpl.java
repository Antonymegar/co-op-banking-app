package com.example.banking_app.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.banking_app.dto.AccountDto;
import com.example.banking_app.entity.Account;
import com.example.banking_app.entity.Transaction;
import com.example.banking_app.exception.AccountException;
import com.example.banking_app.mapper.AccountMapper;
import com.example.banking_app.repository.AccountRepository;
import com.example.banking_app.repository.TransactionRepository;
import com.example.banking_app.service.AccountService;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AccountServiceImpl implements AccountService{
 
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountServiceImpl(AccountRepository accountRepository,TransactionRepository transactionRepository){
        this.accountRepository = accountRepository;
        this.transactionRepository= transactionRepository;
    }
    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        log.info("Creating account for holder: {}", accountDto.getAccountHolderName());

        Account account =AccountMapper.mapToAccount(accountDto);
        Account savedAccount= accountRepository.save(account);

        log.info("Account created successfully with id={}", savedAccount.getId());
        return AccountMapper.mapToAccountDto(savedAccount);
    }
    @Override
    public AccountDto getAccountById(Long id) {
        log.debug("Fetching account with id={}", id);

        Account account = accountRepository.findById(id).orElseThrow(() -> {
            log.warn("Account not found with id={}", id);
            return  new AccountException("Account does not exist");
        });
        
        return AccountMapper.mapToAccountDto(account);
        
    }
    @Override
    public AccountDto deposit(Long id, double amount) {
        log.info("Depositing amount={} to account id={}", amount, id);

        Account account = accountRepository.findById(id).orElseThrow(() -> {
                    log.warn("Deposit failed: account not found id={}", id);
                    return new AccountException("Account does not exist");
                });

        double total = account.getBalance() + amount;
        account.setBalance(total);

        Account savedAccount = accountRepository.save(account);
        log.info("Deposit successful. New balance={} for account id={}",
                savedAccount.getBalance(), id);
                
        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setTransactionType("DEPOSIT");
        transaction.setAmount(amount);
        transactionRepository.save(transaction);
        return AccountMapper.mapToAccountDto(savedAccount);
    }
    @Override
    public AccountDto withdraw(Long id, double amount) {
        log.info("Withdrawing amount={} from account id={}", amount, id);

        Account account = accountRepository.findById(id).orElseThrow(() -> {
                    log.warn("Withdrawal failed: account not found id={}", id);
                    return new AccountException("Account does not exist");
                });
        if(account.getBalance() < amount ){
            throw new RuntimeException("Insufficient amount");
        }

        double total = account.getBalance() - amount;
        account.setBalance(total);
        Account savedAccount = accountRepository.save(account);
        log.info("Withdrawal successful. New balance={} for account id={}",
                savedAccount.getBalance(), id);

        return AccountMapper.mapToAccountDto(savedAccount);
    }
    @Override
    public List<AccountDto> getAllAccounts() {
        log.debug("Fetching all accounts");
        List<Account> accounts= accountRepository.findAll();

        log.debug("Fetched {} accounts", accounts.size());
        return  accounts.stream().map((account) -> AccountMapper.mapToAccountDto(account)).collect(Collectors.toList());
         
    }
    @Override
    public void deleteAccount(Long id) {
        log.info("Deleting account with id={}", id);
        Account account = accountRepository.findById(id).orElseThrow(() -> {
                    log.warn("Delete failed: account not found id={}", id);
                    return new AccountException("Account does not exist");
                });
        
        accountRepository.deleteById(id);
        log.info("Account deleted successfully id={}", id);
    }

    @Override
    @Transactional
    public AccountDto transfer(Long fromAccountId, Long toAccountId, double amount) {

            log.info("Initiating transfer: fromAccountId={}, toAccountId={}, amount={}",
                    fromAccountId, toAccountId, amount);

            if (fromAccountId.equals(toAccountId)) {
                log.warn("Transfer failed: same source and destination account");
                throw new RuntimeException("Cannot transfer to the same account");
            }

            Account fromAccount = accountRepository.findById(fromAccountId)
                    .orElseThrow(() -> {
                        log.warn("Source account not found id={}", fromAccountId);
                        return new RuntimeException("Source account does not exist");
                    });

            Account toAccount = accountRepository.findById(toAccountId)
                    .orElseThrow(() -> {
                        log.warn("Destination account not found id={}", toAccountId);
                        return new RuntimeException("Destination account does not exist");
                    });

            if (fromAccount.getBalance() < amount) {
                log.error("Insufficient funds: fromAccountId={}, balance={}, requested={}",
                        fromAccountId, fromAccount.getBalance(), amount);
                throw new RuntimeException("Insufficient balance");
            }

            // Update balances
            fromAccount.setBalance(fromAccount.getBalance() - amount);
            toAccount.setBalance(toAccount.getBalance() + amount);

            accountRepository.save(fromAccount);
            accountRepository.save(toAccount);

            // Record withdrawal transaction
            Transaction withdrawalTransaction = Transaction.builder()
                    .account(fromAccount)
                    .transactionType("WITHDRAWAL")
                    .amount(amount)
                    .build();
            transactionRepository.save(withdrawalTransaction);

            // Record deposit transaction
            Transaction depositTransaction = Transaction.builder()
                    .account(toAccount)
                    .transactionType("TRANSFER")
                    .amount(amount)
                    .build();
            transactionRepository.save(depositTransaction);

            log.info("Transfer completed successfully: {} -> {} amount={}",
                    fromAccountId, toAccountId, amount);

            return AccountMapper.mapToAccountDto(fromAccount);
        }

    

    
    

    



}
