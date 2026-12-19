public class CarsAssemble {
    private static final int CARS_PER_HOUR_AT_SPEED_ONE = 221;
    public double productionRatePerHour(int speed) {
        double successRate = 1.0;

        if (speed == 10) {
            successRate = 0.77;
        } else if (speed == 9) {
            successRate = 0.80;
        } else if (speed >= 5 && speed <= 8) {
            successRate = 0.90;
        }

        return speed * CARS_PER_HOUR_AT_SPEED_ONE * successRate;
    }

    public int workingItemsPerMinute(int speed) {
        return (int) (productionRatePerHour(speed)/60);
        
    }
}
