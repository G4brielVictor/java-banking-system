package Revisao.application;

import Revisao.service.*;
import Revisao.util.validation.HolderValidator;
import Revisao.entities.Account;
import Revisao.entities.Holder;

import java.text.ParseException;
import java.util.Scanner;

import Revisao.exceptions.*;

public class ConsoleAccount {
    private final Scanner sc;
    private final HolderService holderService;
    private final AccountService accountService;
    private HolderValidator holderValidator;
    private Holder loggedHolder;

    public ConsoleAccount(HolderService holderService, AccountService accountService, HolderValidator holderValidator) {
        this.holderService = holderService;
        this.accountService = accountService;   
        this.holderValidator = holderValidator;
        sc = new Scanner(System.in);
    }

    public void start(){
        System.out.println("===================================================");
        System.out.println("************* Welcome Console Account *************");
        System.out.println("===================================================\n");

        while(true){
            try {
                if(loggedHolder == null){
                    boolean running = showMainHolder();
                    if(!running){
                        break;
                    }
                }
                else {
                    boolean running = showHolderMenu();
                    if(!running){
                        loggedHolder = null;
                        System.out.println("Logged out successfully.");
                    
                    }
                 }
            }
            catch (Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        }

    }
    
    //Menu do cliente
    public Boolean showHolderMenu() {
        System.out.println("\n===== Holder Menu =====");
        
        System.out.println("1. Create a new account\n");
        System.out.println("2. Login an account\n");
        System.out.println("0. Logout\n");
        
        System.out.print("Enter your choice: ");
        var choice = sc.nextInt();
        sc.nextLine(); //Limpa o buffer
        
        switch(choice){
            case 1:
    
                break;
            case 2:
                loginAccount();
                break;
            case 0:
                return false;
            default:
                System.out.println("Invalid choice. Please try again.");
                break;
        }
        return true;
    }

    //Menu of login user
    public Boolean showMainHolder() throws ParseException {
        if(loggedHolder != null) {
            return true;
        }
        System.out.println("===== Holder Login Area =====");

        System.out.println("1. Create a new holder");
        System.out.println("2. Login as an existing holder");
        System.out.println("0. Exit");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); 

        switch(choice){
            case 1:
                createHolder();
                break;
            case 2:
                loginHolder();
                break;
            case 0:
                System.out.println("Exiting the application. Goodbye!");
                return false;
            default:
                System.out.println("Invalid choice. Please try again.");
                break;
        }   

        return true;
    }   

    //Menu of create holder
    public void createHolder() throws ParseException {
        System.out.println("\n========= Create a New Holder =========");
        
        while(true){
            try{
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                holderValidator.validateName(name);

                System.out.print("Enter CPF (11 digits): ");
                String cpf = sc.nextLine();
                holderValidator.validateCpf(cpf);

                System.out.print("Enter email: ");
                String email = sc.nextLine();
                holderValidator.validateEmail(email);

                System.out.print("Enter phone (10 or 11 digits): ");
                String phone = sc.nextLine();
                holderValidator.validatePhone(phone);

                System.out.print("Enter address: ");
                String address = sc.nextLine();
                holderValidator.validateAddress(address);

                holderService.registerHolder(name, cpf, email, phone, address);
                System.out.println("\nHolder created successfully.\n");
                break;
            }

            catch (Exception e){
                System.out.println("Error: " + e.getMessage());
                System.out.println("Please try again.\n");
                continue;
            }   
        }
    }
    
    //login holder
    public void loginHolder() throws ParseException {
        System.out.println("\n========= Holder Login =========");

        System.out.println("Enter your CPF (11 digits): ");
        String cpf = sc.nextLine();

        loggedHolder = holderService.findByCpf(cpf);
        System.out.println("Login successful. Welcome, " + loggedHolder.getName());
    } 
    
    //Create account
    public Account createAccount(){
        System.out.println("\n========= Create a New Account =========");

        System.out.println("Hello, " + loggedHolder.getName() + "! Let's create your account.");

        System.out.println("Write a new password for your account: ");
        var password = sc.nextLine();

        System.out.println("Enter the initial balance for your account: ");
        var initialBalance = sc.nextDouble();

        sc.nextLine(); //Limpa o buffer

        var newAccount = accountService.createAccount(loggedHolder, password, initialBalance);
        System.out.println("Account created successfully. Your account number is: " + newAccount.getNumber());  
        return newAccount;
    }
    
    public Account loginAccount(){
        System.out.println("\n========= Account Login =========");
        System.out.println("Hello, " + loggedHolder.getName() + "! Let's login to your account."); 
        
        System.out.println("Enter your account number: ");
        var accountNumber = sc.nextInt();
        
        sc.nextLine(); //Limpa o buffer
        
        var attempts = 0;
        while (attempts < 3) {
            try {                
                System.out.println("Enter your account password: ");
                var password = sc.nextLine();
                
                accountService.findByNumber(accountNumber);
                var loggedAccount = accountService.authenticateAccount(loggedHolder, accountNumber, password);
                return loggedAccount;
            }
            
            catch (InvalidPasswordException e) {
                attempts++;
                System.out.println("Invalid password. Please try again.");
                if(attempts == 3){
                    System.out.println("Too many failed attempts. Returning to the main menu.");
                    break;
                }
            }
                        
            catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
                break;
            }
            
        }
        return null;
    }
}
