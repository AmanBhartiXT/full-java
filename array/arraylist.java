import java.util.ArrayList;
import java.util.Collection;
class Arraylist{
    public static void main(String[] args) {
        ArrayList<Integer> aman = new ArrayList<>();
        aman.add(10);
        System.out.println(aman.get(0));
        aman.add(1, 58);
        System.out.println(aman.get(1));
        aman.addFirst(45); 
        System.out.println(aman.get(0));
        aman.reversed();
        aman.remove(0);
        System.out.print(aman);

        

        
    }
}