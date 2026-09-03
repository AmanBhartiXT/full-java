public class type_conversion {
    public static void main(String[] args){
        // type conversion in java 
        // implicit type conversion 
        // from smaller data type to bigger data type 
        byte a = 23;
        int b = 32;
        b = a;
        System.out.println("implicit conversion of byte into integer -- " +b);

        // exlpicit conversion from bigger data type to smaller data type 
        int c = 32 ;
        double d = 88.32;
        c = (int)d; // here the type is important for explicit conversion
        // some data will be lost in explicit conversion
        System.out.println("new int after conversion is -- "+c);

        // type promotion

    }
}
