public class add{//defining a class 
    int a = 1;
    int b=2;
    int sum = a+b;
    String c = "";
    void display(){
         System.out.println(c);

    }
    
    }
   
   

   class hero{//a new class where is main class 
    public static void main(String[] args) {
        add a = new add();//object 
       
        a.c = "aman";
        a.display();
    
        
    }
   }

