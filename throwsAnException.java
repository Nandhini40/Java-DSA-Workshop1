//throws 
public class throwsAnException {
   public static int divide (int a,int b)
throws ArithmeticException {
    return a/b;

}
 public static void main(String[] args) {
    int a = 10;
    int b = 10;
    try {
    int result = divide(a, b);
    System.out.println(result);
    
 } catch(ArithmeticException e){
    System.out.println("error while dividing" + e.getMessage());
 }
}
}