import java.util.Scanner;

public class Grade {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your score: ");
        Double grade = scanner.nextDouble();

        if (grade >=70 && grade<=100) {
            System.out.print("You passed");
        }else if (grade <70 && grade >=0) {
            System.out.print("You Failed");
        }else{
            System.out.print("You put invalider number, only accept 0-100");
        }
        scanner.close();
        }
    } 