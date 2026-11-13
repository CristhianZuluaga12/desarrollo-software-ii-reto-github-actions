public class PriceCalculator {
    public double calculate(double price, boolean member) {
        if (member) {
            return price * 0.9;
        }
        return price;
    }
}
