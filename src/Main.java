public class Main {
    public static void main(String[] args) {

        int ticketPrice = 18676;
        int milesPer20Roubles = 1;
        int roublesForOneMile = 20;

        int bonusMiles = ticketPrice / roublesForOneMile * milesPer20Roubles;

        System.out.println("Начисленные бонусные мили: " + bonusMiles);
    }
}
