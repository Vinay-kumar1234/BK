package net.javavk.Banking.service;

import net.javavk.Banking.dto.AccountDto;
import java.util.List;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);

    AccountDto getAccountbyId(Long id);

    AccountDto deposit(Long id, double amount);

    AccountDto withdrawal(Long id, double amount);

    List<AccountDto> getAllAccounts();

    void deleteAccount(Long id);


}
