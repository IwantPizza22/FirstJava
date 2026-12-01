import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int A = scanner.nextInt(); 

        if (A == 67) { 
            System.out.print("Opa eto zhe 67 ");
        } else {
            System.out.print("Ne ponyal =/ ");
            System.out.print("Gde 67???");
        }

        scanner.close(); 
    }
}
