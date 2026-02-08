import java.util.Scanner;

public class Insurancepremiumcalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        String buildingType = sc.next();   // Domestic or Commercial
        double amount = sc.nextDouble();   // Amount insured
        int claims = sc.nextInt();          // Number of previous claims

        double premiumRate = 0;
        double processingCharge = 0;
        double bonusRate = 0;

        // Domestic / Private House
        if (buildingType.equalsIgnoreCase("Domestic")) {

            if (amount < 100000) {
                premiumRate = 0.003;   // 0.3%
            } else {
                premiumRate = 0.0025;  // 0.25%
            }

            processingCharge = 50;

            if (claims == 0) {
                bonusRate = 0.10; // 10% no-claim bonus
            }
        }

        // Commercial Premise
        else if (buildingType.equalsIgnoreCase("Commercial")) {

            if (amount < 250000) {
                premiumRate = 0.005;   // 0.5%
            } else {
                premiumRate = 0.0075;  // 0.75%
            }

            processingCharge = 80;

            if (claims == 0) {
                bonusRate = 0.15; // 15% no-claim bonus
            }
        }

        // Calculation
        double premium = (amount * premiumRate) + processingCharge;

        if (bonusRate > 0) {
            premium = premium - (premium * bonusRate);
        }

        // Output (rounded to 2 decimal places)
        System.out.printf("%.2f", premium);

        sc.close();
    }
  
    
}
