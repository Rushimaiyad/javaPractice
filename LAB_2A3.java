import java.util.Scanner;
public class LAB_2A3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First Number: ");
        int n1 = sc.nextInt();
        System.out.println("Enter Second Number: ");
        int n2 = sc.nextInt();
        System.out.println("Enter Opertion to perform: ");
        String op = sc.next();
        int res;

        switch (op) {
            case "+":
                res= n1+n2;
                System.out.println(res);
                break;

            case "-":
                res= n1-n2;
                System.out.println(res);
                break;

            case "*":
                res= n1*n2;
                System.out.println(res);
                break;

            case "/":
                if(n2!=0){
                    res=n1/n2;
                    System.out.println(res);
                }
                else {
                    System.out.println("Division by zero is not allowed.");
                }
                
                break;
        
            default:
                System.out.println("Invalid opertion");
        }
        sc.close();




    }
}
