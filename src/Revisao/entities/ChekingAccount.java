package Revisao.entities;

public class ChekingAccount extends Account {
    
    private Double withdrawLimit;

    public ChekingAccount() {
        super();
    }

    public ChekingAccount(Integer number, Holder holder, Double balance, Double withdrawLimit) {
        super(number, holder, balance);
        this.withdrawLimit = withdrawLimit;
    }

    public Double getWithdrawLimit() {
        return withdrawLimit;
    }

    public void setWithdrawLimit(Double withdrawLimit) {
        this.withdrawLimit = withdrawLimit;
    }
}
