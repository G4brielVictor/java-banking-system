package Revisao.application;

import Revisao.repository.*;
import Revisao.service.*;
import Revisao.util.validation.*;

public class App {
    public static void main(String[] args) throws Exception {
        HolderValidator holderValidator = new HolderValidator();
        HolderRepository holderRepository = new HolderRepository();
        AccountRepository accountRepository = new AccountRepository();
        AccountValidator accountValidator = new AccountValidator();

        HolderService holderService = new HolderService(holderRepository, holderValidator);
        AccountService accountService = new AccountService(accountRepository, accountValidator);

        ConsoleAccount consoleAccount = new ConsoleAccount(holderService, accountService, holderValidator);
        
        consoleAccount.start(); 
    }
}
 