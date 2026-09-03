
import java.util.Scanner;
public class project3 {
    public static void main(String[] args) {
        // grading system and result making system
        Scanner sc = new Scanner(System.in);
        
        System.out.println("1. By seperate subject ");
        System.out.println("2. By full marks ");
        System.out.print("choose any one -- ");

        int choice = sc.nextInt();
        if (choice == 1){
            System.out.print("enter the marks of english --");
            int english = sc.nextInt();
            System.out.print("enter the marks of  math --  ");
            int maths = sc.nextInt();
            System.out.print("enter the marks of hindi -- ");
            int hindi = sc.nextInt();
            System.out.print("enter the marks of  science--- ");
            int science  = sc.nextInt();
            System.out.print("enter the marks of social science --");
            int sst = sc.nextInt();

            int total = english + maths + hindi + science+sst;
            if(total>=450 && total <=500){
                System.out.println("grade A total marks " +total);
            }
            else if (total >=400 && total<450){
                System.out.println("Grade B total marks " + total);
            }
            else if ( total >= 350 && total<400){
                System.out.println("grade c total marks "+total);
            }
            else if (total >=150 && total<350 ){
                System.out.println("garde d ");
            }
            else {
                System.out.println("fail");
                    
                
            }


        }

        else if (choice==2){
            System.out.print("enter your total marks out of 500-- ");
            int total = sc.nextInt();
            if(total>=450 && total <=500){
                System.out.println("grade A total marks " +total);
            }
            else if (total >=400 && total<450){
                System.out.println("Grade B total marks " + total);
            }
            else if ( total >= 350 && total<400){
                System.out.println("grade c total marks "+total);
            }
            else if (total >=150 && total<350 ){
                System.out.println("garde d ");
            }
            else {
                System.out.println("fail");
                    
                
            }
        }
        else {
            System.out.print("enter a valid choice ");
        }

        sc.close();
    }
    
}
