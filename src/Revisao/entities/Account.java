package Revisao.entities;

import java.util.ArrayList;
import java.util.List;

public class Account {

    private Holder holder;
    private Integer number;
    private Double balance;
    private String password;
    
    private final List<Transaction> transactions = new ArrayList<>();

    public Account() {
    }

    public Account(Holder holder, Integer number, String password, Double balance) {
        this.holder = holder;
        this.number = number;
        this.password = password;
        this.balance = balance;
    }

    public Integer getNumber() {
        return number;
    }

    public Holder getHolder() {
        return holder;
    }

    public void setHolder(Holder holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    public String getPassword() {
        return password;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
}
