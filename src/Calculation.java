public class Calculation implements ICalculation {
    private double price;

    public Calculation(double price) {
        this.price = price;
    }

    @Override
    public double GetVat() {
        return price * 0.15; // 15% VAT
    }

    @Override
    public double GetDiscount() {
        return price * 0.05; // 5% Discount
    }

    @Override
    public double GetTotal() {
        // Total: (Price - Discount) + VAT
        return (price - GetDiscount()) + GetVat();
    }
}