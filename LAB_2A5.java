import java.util.Scanner;
public class LAB_2A5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter temp in Fahrenheit:");
        double f = sc.nextDouble();
        double cel;
        cel = (f-32)* 5/9;
        System.out.println("temp in celsius is:" + cel);
        sc.close();

    }
}
