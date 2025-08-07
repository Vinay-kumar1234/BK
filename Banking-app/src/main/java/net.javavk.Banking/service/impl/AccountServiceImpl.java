package net.javavk.Banking.service.impl;

import jakarta.persistence.EntityNotFoundException;
import net.javavk.Banking.dto.AccountDto;
import net.javavk.Banking.entity.Account;
import net.javavk.Banking.mapper.AccountMapper;
import net.javavk.Banking.repository.AccountRepository;
import net.javavk.Banking.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service //to create auto spring bean
public class AccountServiceImpl implements AccountService {

    private AccountRepository accountRepository;


    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto){
        Account account = new AccountMapper().mapToAccount(accountDto);
        Account savedAccount = accountRepository.save(account);//it return saved entity
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountbyId(Long id) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow(()->new EntityNotFoundException("Account not found"));
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto deposit(Long id, double amount) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow(()->new EntityNotFoundException("Account not found"));
        double total = account.getBalance() + amount;
        account.setBalance(total);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }


    @Override
    public AccountDto withdrawal(Long id, double amount) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow(()->new EntityNotFoundException("Account not found"));

        if(account.getBalance() < amount){
            throw new RuntimeException("Insufficient funds");
        }

        double total = account.getBalance() - amount; // withdrawing
        account.setBalance(total);
        Account savedAccount = accountRepository.save(account);

        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account> accounts = accountRepository.findAll();//findAll return list of accounts
        return accounts.stream().map((account) -> AccountMapper.mapToAccountDto(account))
                .collect(Collectors.toList());

    }

    @Override
    public void deleteAccount(Long id) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow(()->new EntityNotFoundException("Account not found"));
        accountRepository.deleteById(id);

    }
}
