import java.util.Scanner;
public class project1 {
    public static void main(String[] args) {
        // this is for practice of conditional and operators in java
        // project on making a calculator
        Scanner sc = new Scanner(System.in);
        System.out.println("welcome to the calculator made in java");
        double a ;
        double b;
        char c;
        double result ;
        System.out.println("enter your first number -- ");
        a = sc.nextDouble();
        System.out.println("enter your second number -- ");
        b = sc.nextDouble();
        System.out.println("choose the operation to perform + , - , * , /");
        c = sc.next().charAt(0);
        switch (c) {
            case '+':
                result = a + b;
                System.out.println(result);
                break;
            case '-':
                result = a - b ;
                System.out.println(result); 
                break;   
            case '*':
                result = a * b ;
                System.out.println(result);
                break;  
            case '/':
                result = a / b;
                System.out.println(result);
                break;

        
            default:
                System.out.println("enter a valid operation");
                break;
        }




    }
}
