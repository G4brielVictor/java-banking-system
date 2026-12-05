package Revisao.entities;

public class ChekingAccount extends Account {
    
    private Double withdrawLimit;

    public ChekingAccount() {
        super();
    }

    public ChekingAccount(Holder holder, Integer number, Double balance, String password, Double withdrawLimit) {
        super(holder, number, password, balance);
        this.withdrawLimit = withdrawLimit;
    }

    public Double getWithdrawLimit() {
        return withdrawLimit;
    }

    public void setWithdrawLimit(Double withdrawLimit) {
        this.withdrawLimit = withdrawLimit;
    }
}
