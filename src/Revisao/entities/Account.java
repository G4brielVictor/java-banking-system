package Revisao.entities;

import java.util.ArrayList;
import java.util.List;

public class Account {

    private Holder holder;
    private Integer number;
    private Double balance;
    
    private final List<Transaction> transactions = new ArrayList<>();

    public Account() {
    }

    public Account(Integer number, Holder holder, Double balance) {
        this.number = number;
        this.holder = holder;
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

    public List<Transaction> getTransactions() {
        return transactions;
    }

}
