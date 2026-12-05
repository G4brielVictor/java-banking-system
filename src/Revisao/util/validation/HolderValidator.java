package Revisao.util.validation;

import Revisao.exceptions.InvalidCpfException;
import Revisao.exceptions.InvalidHolderDataException;

public class HolderValidator {
    
    public void holderValidation(String name, String cpf, String email, String phone, String address) {
        //Validation of name.
        if(name == null || name.isBlank()){
            throw new InvalidHolderDataException("Name cannot be empty or blank.");
        }

        //Validation of CPF and normalization.
        validateCpf(cpf);
        
        //Validation of dates.
        if(email == null || email.isBlank() || !email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")){
            throw new InvalidHolderDataException("Email must be in a valid format and cannot be empty or blank.");
        }

        if(phone == null || phone.isBlank() || !phone.matches("\\d{10,11}")){
            throw new InvalidHolderDataException("Phone must be 10 or 11 digits and cannot be empty or blank.");
        }

        if(address == null || address.isBlank()){
            throw new InvalidHolderDataException("Address cannot be empty or blank.");
        }
    }
    
    //Sobrecarga
    public void holderValidation(String email, String phone, String address) {
        //Validation of dates.
        if(email == null || email.isBlank() || !email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")){
            throw new InvalidHolderDataException("Email must be in a valid format and cannot be empty or blank.");
        }

        if(phone == null || phone.isBlank() || !phone.matches("\\d{10,11}")){
            throw new InvalidHolderDataException("Phone must be 10 or 11 digits and cannot be empty or blank.");
        }

        if(address == null || address.isBlank()){
            throw new InvalidHolderDataException("Address cannot be empty or blank.");
        }
    }

    public void validateName(String name) {
        if(name == null || name.isBlank()){
            throw new InvalidHolderDataException("Name cannot be empty or blank.");
        }
    }

    public void validateCpf(String cpf) {
        if(cpf == null || cpf.isBlank() || !cpf.matches("[0-9]{11}")){
            throw new InvalidCpfException("CPF must be 11 digits and cannot be empty or blank.");
        }
    }

    public void validateEmail(String email) {
        if(email == null || email.isBlank() || !email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")){
            throw new InvalidHolderDataException("Email must be in a valid format and cannot be empty or blank.");
        }
    }

    public void validatePhone(String phone) {
        if(phone == null || phone.isBlank() || !phone.matches("\\d{10,11}")){
            throw new InvalidHolderDataException("Phone must be 10 or 11 digits and cannot be empty or blank.");
        }
    }

    public void validateAddress(String address) {
        if(address == null || address.isBlank()){
            throw new InvalidHolderDataException("Address cannot be empty or blank.");
        }
    }
}
