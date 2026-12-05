package Revisao.application;

import Revisao.repository.HolderRepository;
import Revisao.service.HolderService;
import Revisao.util.validation.HolderValidator;

public class App {
    public static void main(String[] args) throws Exception {
        HolderValidator holderValidator = new HolderValidator();
        HolderRepository holderRepository = new HolderRepository();

        HolderService holderService = new HolderService(holderRepository, holderValidator);
        ConsoleAccount consoleAccount = new ConsoleAccount(holderService, holderValidator);
        
        consoleAccount.start(); 
    }
}
