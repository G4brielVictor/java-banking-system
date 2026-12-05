package Revisao.application;

import Revisao.service.HolderService;
import Revisao.util.validation.HolderValidator;
import Revisao.entities.Holder;

import java.text.ParseException;
import java.util.Scanner;

public class ConsoleAccount {
    private final Scanner sc;
    private final HolderService holderService;
    private HolderValidator holderValidator;
    private Holder loggedHolder;

    public ConsoleAccount(HolderService holderService, HolderValidator holderValidator) {
        this.holderService = holderService;
        this.holderValidator = holderValidator;
        sc = new Scanner(System.in);
    }

    public void start(){
        System.out.println("*** Welcome Console Account ***");
        System.out.println("===============================");

        while(true){
            try {
                if(loggedHolder == null){
                    boolean running = showMainHolder();
                    if(!running){
                        break;
                    }
                }
                /*else {
                    boolean running = showHolderMenu();
                    if(!running){
                        this.loggedHolder = null;
                        System.out.println("Logged out successfully.");
                    
                    }
                 }*/
            }
            catch (Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        }

    }

    //Menu of login user
    public Boolean showMainHolder() throws ParseException {
        System.out.println("=== Holder Login Area ===");

        System.out.println("1. Create a new holder");
        System.out.println("2. Exit");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); 

        switch(choice){
            case 1:
                createHolder();
                break;
            case 2:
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
        System.out.println("\n\n");

        while(true){
            try{
                System.out.println("=== Create a New Holder ===");
                
                System.out.print("Enter name: ");
                String name = sc.nextLine();

                if(holderValidator.validateName(name)){
                    System.out.println("Invalid name. Please try again.");
                    continue;
                }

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
                System.out.println("Holder created successfully.");
                break;
            }

            catch (Exception e){
                System.out.println("Error: " + e.getMessage());
                System.out.println("Please try again.\n");
                continue;
            }   
        }
    }
}
