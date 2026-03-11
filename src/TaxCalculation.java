public class TaxCalculation {
    public static void main(String[] args) {
        double netPrice = 9.99;
        double vat = 0.23;
        double grossPrice = netPrice * (1 + vat);
        System.out.println("Gross price of 1 product (double): " + grossPrice);
        double totalGross = grossPrice * 10000;
        System.out.println("Total gross price for 10,000 pcs (double): " + totalGross);
        double totalNet = totalGross / (1 + vat);
        System.out.println("Total net price for 10,000 pcs (double): " + totalNet);
    }
}
