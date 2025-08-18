public class Main {
    public static void main(String[] args) {

        // инициализация метода
        BonusMilesService service = new BonusMilesService();
        // ввод данных баланса и пополнения
        int balance = 100;
        int transactionRub = 10_100;
        // проверка условия бонусной программы
        int bonusScore = service.calculate(transactionRub);
        // вывод всех данных в виде текста для пользователя
        System.out.println("\nВаш баланс: " + balance +
                " руб.\n\nК начислению:" + transactionRub +
                " руб.\n\nБонусов начислено:" + bonusScore +
                "\n\nИтого:" + (balance + transactionRub + bonusScore) +
                " руб.");

        // сохранение нового бонусного счёта
        balance = balance + bonusScore + transactionRub;
    }
}