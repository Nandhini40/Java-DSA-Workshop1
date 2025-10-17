
public class checkAge{
public static void checkAge(int age) {
        if(age < 18){
            throw new ArithmeticException("not eligible for vote ");
        }else {
            System.out.println("eligible for vote");
    }
}
public static void main(String[] args) {
    int age = 5;
    try {
        checkAge(age);
     } catch (Exception e) {
        System.out.println("error with this age" + e. getMessage());

    }
}
 }