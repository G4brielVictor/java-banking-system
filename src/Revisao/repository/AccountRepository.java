package Revisao.repository;

import java.util.ArrayList;
import java.util.List;

import Revisao.entities.Account;
import Revisao.exceptions.*;

public class AccountRepository {

    private List<Account> accounts = new ArrayList<>();
    
    public void save(Account account) {
        // Implement the logic to save the account to a database or any storage
        for(Account acc : accounts){
            if(acc.getNumber().equals(account.getNumber())){
                throw new DuplicateAccountNumberException("Account with number " + account.getNumber() + " already exists.");
            }
        }
        accounts.add(account);
    }

    public void remove(Account account) {
        accounts.remove(account);
    }

    public List<Account> findAll() {
        // Implement the logic to retrieve all accounts from a database or any storage
        List<Account> allAccounts = new ArrayList<>();
        allAccounts.addAll(accounts);

        return allAccounts; 
    }

    public Account findByNumber(Integer number) {
        for(Account acc : accounts) {
            if(acc.getNumber().equals(number)) {
                return acc;
            }  
        } 
        return null;
    } 

    public List<Account> findByHolderCpf(String cpf){
        List<Account> holderAccounts = new ArrayList<>();

        for(Account acc : accounts) {
            if(acc.getHolder().getCpf().equals(cpf)) {
                holderAccounts.add(acc);
            }
        }        
        return holderAccounts;
    } 
}
