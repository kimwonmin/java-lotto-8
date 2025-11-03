package lotto;

public class ProfitCalculator {
    private static final int DECIMAL_PLACES = 1;

    public double calculateProfitRate(long totalPrize, int purchaseAmount) {
        if (purchaseAmount == 0) {
            return 0.0;
        }
        double profitRate = (double) totalPrize / purchaseAmount * 100;
        return roundToDecimalPlace(profitRate);
    }

    private double roundToDecimalPlace(double value) {
        double multiplier = Math.pow(10, DECIMAL_PLACES);
        return Math.round(value * multiplier) / multiplier;
    }
}
