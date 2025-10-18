package org.example;

import java.math.BigDecimal;

public class User {
    private long account; // думаю, что число аккаунтов будет много
    private BigDecimal balance;

    public User(long account) {
        this.account = account;
        this.balance = new BigDecimal(0);
    }

    public long getAccount() {
        return account;
    }

    public void setAccount(int account) {
        this.account = account;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
