import java.util.*;

public class todo{
    private Scanner sc = new Scanner(System.in);
    private ArrayList<String> work = new ArrayList<>();

    public void addtask(){
        System.out.print("enter the task to add --- ");
        work.add(sc.nextLine());
        System.out.println("task added successfully");  

    }
    public void update(){
        int i ;
        System.out.print("enter the task number to update -- ");
        i = sc.nextInt();
        sc.nextLine();
    
        System.out.print("enter updated task -- ");
        String update = sc.nextLine();
        work.set((i-1),update);
        System.out.println("update successfully");
        

    }

    public void delete(){
        int i;
        System.out.print("enter the task number to delete");
        i = sc.nextInt();
        work.remove((i-1));
        System.out.println("delete successfully");

    }
    public void display(){
        for(int i =0; i<work.size();i++){
            System.out.println((i+1)+". " +work.get(i));

        }
       
    }

}

class full{
    public static void main(String[] args) {
        Scanner mx = new Scanner(System.in);
        todo aman = new todo();
        int choice;
        boolean a = true;
        while(a){
        try{
            while (true) {
                System.out.println("\n---- MENU ----");
                System.out.println("1. Add a new task");
                System.out.println("2. Display All Task");
                System.out.println("3. Update Task");
                System.out.println("4. delete a task");
                System.out.println("5. exit ");
                System.out.print("make your choice ---- ");
    
                choice = mx.nextInt();
                mx.nextLine(); // consume newline
                switch (choice) {
                    case 1:
                        aman.addtask();
                        break;
                    case 2:
                        aman.display();
                        break;   
                    case 3:
                        aman.update();
                        break;
                    case 4:
                        aman.delete();
                        break;
                    case 5:
                        break;        
                    default:
                        System.out.println("enter a valid choice");
                        break;
                }
            }
        } 
         catch (InputMismatchException e) {
            System.out.println("invalid input!");
            
        }
        a = false;

    }


    }
}


