import java.util.Scanner;

public class Discount {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter total spent: ");
        Double totalSpent = scanner.nextDouble();
        Double totalPay = totalSpent;
        Double discount = 0.00;
        if (totalSpent >= 2000000) {
            //get 20% discount if total spent is greater than 1000000
            discount = 20/100 * totalSpent;
            totalPay = totalSpent - discount;
        }else if (totalSpent >= 1000000) {
            //get 10% discount if total spent is greater than 1000000
            discount = 10/100 * totalSpent;
        }
        totalPay = totalSpent - discount;
        System.out.println("total payment: "+ totalPay);
        scanner.close();
    }
}