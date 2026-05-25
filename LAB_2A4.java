import java.util.Scanner;
public class LAB_2A4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter radius of circle:");
        double r = sc.nextDouble();
        double res;
        res = Math.PI * r * r;
        System.out.println("Area of circle is:" + res);
        sc.close();
    }
}
