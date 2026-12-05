package Revisao.repository;

import java.util.ArrayList;
import java.util.List;

import Revisao.entities.Holder;

import Revisao.exceptions.*;

public class HolderRepository {
    
    private List<Holder> holders = new ArrayList<>();

    public Holder save(Holder holder){
        for(Holder client : holders){
            if(client.getCpf().equals(holder.getCpf())){
                throw new DuplicateCpfException("Holder with CPF " + holder.getCpf() + " already exists.");
            }
        }
        holders.add(holder);
        return holder;
    }

    public Holder remove(Holder holder){
        holders.remove(holder);
        return holder;
    }

    public List<Holder> findAll(){
        List<Holder> allHolders = new ArrayList<>();
        allHolders.addAll(holders);

        return allHolders;
    }

    public Holder findByCpf(String cpf){
        for(Holder client : holders){
            if(client.getCpf().equals(cpf)){
                return client;
            }
        }
        return null;
    }
    
}
