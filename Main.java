import java.util.Scanner;

public class Main {
    public static void main(String... oddeve) {
        Scanner mhk = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int i = mhk.nextInt();

        if (i % 2 == 0) {
            System.out.println(i + " is Even");
        } else {
            System.out.println(i + " is Odd");
        }
    }
}
