import java.math.BigDecimal;
import java.math.RoundingMode;

public class Main {  // change Task4 to Main

  public static void main(String[] args) {

    double netPrice = 9.99;
    double vat = 0.23;
    double grossPrice = netPrice * (1 + vat);
    System.out.println("Gross price using double: " + grossPrice);

    double totalGross = grossPrice * 10000;
    System.out.println("Total gross for 10000 products (double): " + totalGross);

    double calculatedNet = totalGross / (1 + vat);
    System.out.println("Net value calculated back (double): " + calculatedNet);

    BigDecimal net = new BigDecimal("9.99");
    BigDecimal vatRate = new BigDecimal("0.23");
    BigDecimal multiplier = new BigDecimal("10000");

    BigDecimal gross = net.multiply(BigDecimal.ONE.add(vatRate));
    System.out.println("Gross price using BigDecimal: " + gross);

    BigDecimal total = gross.multiply(multiplier);
    System.out.println("Total gross for 10000 products (BigDecimal): " + total);

    BigDecimal netAgain = total.divide(BigDecimal.ONE.add(vatRate), 2, RoundingMode.HALF_UP);
    System.out.println("Net value calculated back (BigDecimal): " + netAgain);
  }
}