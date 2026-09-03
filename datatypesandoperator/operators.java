public class operators {
    public static void main(String[] args) {
        // arithmetic operator in java 
        int a = 6;
        int b=10;
        int sum = a+b;
        int sub = a-b;
        int mul = a*b;
        int div = a/b;
        int mod = a%b;
        int pre_increment = a++;
        int post_increment = ++a;
        System.out.println("sum -"+sum+" subtract - "+sub+" mul - "+mul+" div-- "+div+" mod - " +mod+" pre increment - "+pre_increment+" post increment -" +post_increment);
        //relational operator in java 
        int c = 45;
        int d = 88;
        boolean grater_than = c<d;
        boolean smaller_than = c>d;
        boolean is_equal = c==d;
        boolean not_equal = c!=d;
        boolean grater_than_equal = c<=d;
        boolean smaller_than_equal = c>=d;
        System.out.println(grater_than);
        System.out.println(smaller_than);
        System.out.println(is_equal);
        System.out.println(not_equal);
        System.out.println(grater_than_equal);
        System.out.println(smaller_than_equal);


        // logical operator in java 
        // and or not && and || or ! not
        int g= 10;
        int z = 20;
        int o = 40;
        int h = 20;

        boolean logical_result = g<o && z==h;
        System.out.println("logical operation result = "+logical_result);

        


    }
}
