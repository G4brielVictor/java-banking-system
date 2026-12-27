package Revisao.service;

import Revisao.repository.AccountRepository;
import Revisao.entities.*;
import Revisao.exceptions.*;
import Revisao.util.validation.AccountValidator;

public class AccountService {
    
    private AccountRepository accountRepository;
    private AccountValidator accountValidator;

       
    public AccountService(AccountRepository accountRepository, AccountValidator accountValidator) {
        this.accountRepository = accountRepository;
        this.accountValidator = accountValidator;
    }
    
    public Account createAccount(Holder holder, String password, Double initialBalance) {
        int accountNumber = 1000;

        while(accountRepository.findByNumber(accountNumber) != null) {
            accountNumber++;
        }
        
        accountValidator.passwordValidation(password);
        
        Account newAccount = new Account(holder, accountNumber, password, initialBalance);
        accountRepository.save(newAccount);
        return newAccount;
    }
    
    public Account authenticateAccount(Holder holder, Integer accountNumber, String password){
        Account loginAccount = findByNumber(accountNumber);
        
        if(!holder.getCpf().equals(loginAccount.getHolder().getCpf())){
            throw new InvalidHolderDataException("Invalid Holder.");
        }
         
        if(!loginAccount.getPassword().equals(password)){
            throw new InvalidPasswordException("Invalid password.");
        }
        
        return loginAccount;   
    }
    
    

    public Account findByNumber(Integer number) {
        Account account = accountRepository.findByNumber(number);
        if(account == null){
            throw new AccountNotFoundException("Account with number " + number + " not found.");
        }
        
        return account;
    }
}
