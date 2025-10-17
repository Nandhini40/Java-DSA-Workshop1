public class recursionDemo {
    public static int addIntegers(int n){
        if(n == 1) return 1;
        else return n + addIntegers(n - 1);
    }
    public static void main(String[] args) {
        int n = 8;
        System.out.println(addIntegers(n));
        
    }
}