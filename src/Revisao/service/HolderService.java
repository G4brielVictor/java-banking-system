package Revisao.service;

import java.text.ParseException;

import javax.swing.text.MaskFormatter;

import Revisao.entities.Holder;
import Revisao.exceptions.*;
import Revisao.repository.HolderRepository;
import Revisao.util.validation.HolderValidator;

public class HolderService {
    
    private HolderRepository holderRepository;
    private HolderValidator holderValidator;

    public HolderService(HolderRepository holderRepository, HolderValidator holderValidator) {
        this.holderRepository = holderRepository;
        this.holderValidator = holderValidator;
    }

    public Holder registerHolder(String name, String cpf, String email, String phone, String address) throws ParseException {
        holderValidator.holderValidation(name, cpf, email, phone, address);

        String formattedCpf = formatterCpf(cpf);
        
        for(Holder existingHolder : holderRepository.findAll()){
            if(existingHolder.getCpf().equals(formattedCpf)){
                throw new DuplicateCpfException("Holder with CPF " + formattedCpf + " already exists.");
            }
        }        
        
        Holder newHolder = new Holder(name, formattedCpf, email, phone, address);
        holderRepository.save(newHolder);

        return newHolder;
    }



    public Holder findByCpf(String cpf) throws ParseException {
        holderValidator.validateCpf(cpf);

        String formattedCpf = formatterCpf(cpf);
        Holder holder = holderRepository.findByCpf(formattedCpf);
        
        if(holder == null){
            throw new HolderNotFoundException("Holder with CPF " + formattedCpf + " not found.");
        }

        return holder;
    }

    public void updateHolder(String cpf, String email, String phone, String address) throws ParseException {
        Holder holder = findByCpf(cpf);

        holderValidator.holderValidation(email, phone, address);

        holder.setEmail(email);
        holder.setPhone(phone);
        holder.setAddress(address);
    }

    public String formatterCpf(String cpf) throws ParseException {
        MaskFormatter formatter = new MaskFormatter("###.###.###-##");

        formatter.setValueContainsLiteralCharacters(false);

        return formatter.valueToString(cpf);
    }
}