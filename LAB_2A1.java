import java.util.Scanner;
public class LAB_2A1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        int n1 = sc.nextInt();
        System.out.println("Enter second number:");
        int n2 = sc.nextInt();
        int sum = n1 + n2;
        System.out.println("The sum of " + n1 + " and " + n2 + " is: " + sum);
sc.close();

    }
}