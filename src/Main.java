public class Main {
    public static void main(String[] args) {

        // ввод данных
        int balance = 100;
        int transactionRub = 1199;

        // проверка условия бонусной программы
        int bonusScore = (transactionRub >= 1000) ? (transactionRub / 100) : 0;

        // вывод
        System.out.println("\nВаш баланс: " + balance +
                " руб.\n\nК начислению:" + transactionRub +
                " руб.\n\nБонусов начислено:" + bonusScore +
                "\n\nИтого:" + (balance + transactionRub + bonusScore) +
                " руб.");

        // сохранение нового бонусного счёта
        balance = balance + bonusScore + transactionRub;
    }
}