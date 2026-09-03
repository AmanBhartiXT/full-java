import java.util.Scanner;
public class project2 {
    public static void main(String[] args){
        // program to find wether a person is eligible for voting or not 
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your age  -- ");
        int age = sc.nextInt();
        if(age>18){
            System.out.print("eligible for voting and driving lisence");

        }
        else {
            System.out.print("minor not eligible for voting and driving lisence");
        }

    

    }
}
