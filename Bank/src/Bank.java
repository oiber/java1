
import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double account = 50000;
        double credit;
        double deposit;
        int choice;

        do {
            System.out.println("1. Проверить счёт");
            System.out.println("2. Пополнить счёт");
            System.out.println("3. Рассчитать кредит");
            System.out.println("4. Рассчитать вклад");
            System.out.println("5. PIN код");
            System.out.println("6. Снять деньги");
            System.out.println("0. Выход");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Баланс: " + account);
                    break;

                case 2:
                    System.out.println("Введите сумму пополнения:");
                    double amount = scanner.nextDouble();

                    if (amount > 0) {
                        account += amount;
                        System.out.println("Новый баланс: " + account);
                    } else {
                        System.out.println("Сумма должна быть положительной");
                    }
                    break;

                case 3:
                    System.out.println("Введите сумму кредита:");
                    credit = scanner.nextDouble();

                    if (credit <= 0) {
                        System.out.println("Некорректная сумма");
                    } else if (credit < 10000) {
                        System.out.println("Небольшой кредит");
                    } else {
                        double payment = credit * 0.01
                                + credit * 0.21 / 12;
                        System.out.println("Минимальный платёж: " + payment);
                    }
                    break;

                case 4:
                    System.out.println("Введите сумму вклада:");
                    deposit = scanner.nextDouble();

                    if (deposit > 0) {

                        double profit = 0;

                        for (int month = 1; month <= 4; month++) {
                            profit += deposit * 0.13 / 12;
                            System.out.println("Месяц: " + month);
                        }

                        System.out.println("Доход за 4 месяца: " + profit);
                        System.out.println("Итоговая сумма: " + (deposit + profit));
                    } else {
                        System.out.println("Некорректная сумма");
                    }
                    break;

                case 5:

                    int pin = 1234;
                    int enteredPin;
                    int attempts = 0;

                    while (attempts < 3) {
                        System.out.println("Введите PIN-код:");
                        enteredPin = scanner.nextInt();

                        if (enteredPin == pin) {
                            System.out.println("PIN-код верный!");
                            break;
                        }

                        attempts++;
                        System.out.println("Неверный PIN-код");
                    }

                    if (attempts == 3) {
                        System.out.println("Попытки закончились");
                    }
                    break;

                case 6:

                    System.out.println("Введите сумму снятия:");
                    double withdrawal = scanner.nextDouble();

                    if (canWithdraw(account, withdrawal)) {
                        account -= withdrawal;
                        System.out.println("Деньги сняты");
                        System.out.println("Новый баланс: " + account);
                    } else {
                        System.out.println("Недостаточно средств или неверная сумма");
                    }
                    break;

                case 0:
                    System.out.println("Выход из программы");
                    break;

                default:
                    System.out.println("Такой операции нет");
            }

        } while (choice != 0);

        scanner.close();
    }


    public static boolean canWithdraw(double account, double amount) {
        if (amount <= 0) {
            return false;
        }

        if (account >= amount) {
            return true;
        }

        return false;
    }
}
