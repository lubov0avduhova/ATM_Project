package org.example;

import java.math.BigDecimal;
import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        User user = new User(1);

        ATM atm = new ATM();

        atm.addUser(user);


        System.out.printf("Общие количество денег на счете пользователя: %s \n",
                atm.getUserBalance(user.getAccount()).toString());

        BigDecimal fundMoney = new BigDecimal(1000);
        System.out.printf(
                "Сумма %s на счет пользователя с ID - %d были зачислены: %s \n",
                fundMoney.toString(), user.getAccount(), atm.fundUserBalance(user.getAccount(), fundMoney)
        );


        System.out.printf("Общие количество денег на счете пользователя: %s \n",
                atm.getUserBalance(user.getAccount()).toString());

        BigDecimal withdrawMoney = new BigDecimal(500);
        System.out.printf(
                "Сумма %s со счета пользователя - %d была снята: %s \n",
                fundMoney, user.getAccount(), atm.withdrawUserBalance(user.getAccount(), withdrawMoney)
        );


        System.out.printf("Общие количество денег на счете пользователя: %s \n",
                atm.getUserBalance(user.getAccount()).toString());

        System.out.println();
        try {
            System.out.println("Проверка исключения на снятие большей суммы, чем есть на балансе \n");

            atm.withdrawUserBalance(user.getAccount(), withdrawMoney.multiply(new BigDecimal(5)));
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
        try {
            System.out.println("Проверка исключения на отрицательный ID пользователя \n");

            atm.withdrawUserBalance(-1, fundMoney);
        } catch (NoSuchElementException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}