package org.example;

import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Stream;

/*
банкомат должен иметь
пользователя - его аккаунт, баланс

сам банкомат должен показывать баланс
банкомат должен дать пользователю снять и положить деньги
проверка, что денег достаточно (если снять)
 */
public class ATM {

    private final List<User> users;

    public ATM() {
        this.users = new LinkedList<>(); // так как будут добавляться пользователи, то думаю linked лучше array
    }

    public BigDecimal getUserBalance(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id пользователя не должно быть ниже или равно нулю");
        }
        return users.stream()
                .filter(foundUser -> foundUser.getAccount() == id)
                .findFirst()
                .map(User::getBalance)
                .orElseThrow(() -> new NoSuchElementException("Пользователь не найден"));
    }

    //снять
    public boolean withdrawUserBalance(long id, BigDecimal money) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id пользователя не должно быть ниже или равно нулю");
        }

        User user = users.stream()
                .filter(foundUser -> foundUser.getAccount() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Пользователь не найден"));

        BigDecimal newBalance = user.getBalance().subtract(money);

        if ((newBalance).compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Недостаточно средств для снятия");
        }

        user.setBalance(newBalance);

        return true;
    }

    //пополнить
    public boolean fundUserBalance(long id, BigDecimal money) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id пользователя не должно быть ниже или равно нулю");
        }

        User user = users.stream()
                .filter(foundUser -> foundUser.getAccount() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Пользователь не найден"));

        BigDecimal newBalance = user.getBalance().add(money);

        user.setBalance(newBalance);
        return true;
    }


    public void addUser(User newUser) {
        if (newUser.getAccount() <= 0) {
            throw new IllegalArgumentException("Id пользователя не должно быть ниже или равно нулю");
        }

        Stream<User> user = users.stream().filter(foundUser -> foundUser.getAccount() == newUser.getAccount());

        if (user.findFirst().isPresent()) {
            throw new NoSuchElementException("Пользователь уже существует");
        } else {
            users.add(newUser);
        }
    }
}
