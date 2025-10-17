import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class comparator {
    public static void main(String[] args) {
        //comparator
       /*  Comparator<Integer> com = (a,b)->a.compareTo(b);
        System.out.println(com.compare(14, 54));
        System.out.println(com.compare(15, 24));*/
        //predicate
        Predicate<Integer>isEven = number -> number % 2 == 0;
        System.out.println(isEven.test(11));
        System.out.println(isEven.test(12));
        //consumer
        Consumer<String>greet = greeting-> System.out.println(greeting);
        greet.accept("welcome");
        //function
        Function<String , Integer> strLength = str->str.length();
        System.out.println(strLength.apply("java DSA"));





    }
    
}