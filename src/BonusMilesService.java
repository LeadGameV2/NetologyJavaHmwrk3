public class BonusMilesService {

    public int calculate(int transactionRub) {
        return (transactionRub >= 1000) ? (transactionRub / 100) : 0;
    }
}
