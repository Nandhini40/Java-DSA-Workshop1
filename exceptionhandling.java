public class exceptionhandling {
//    public static void main(String[] args) {
       /*  int a= 10;
        int b = 0;
        int score[] = {23, 25, 28};
        try {
            int result = a/b;
            System.out.println(score[5]);
            System.out.println(result);
        }catch(ArithmeticException e){
            System.out.println("error while arthematic operation");
            
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("you are going out of limit");
        }
        System.out.println("hello world");*/
        public static int divide(int a,int b)
        throws ArithmeticException{
            return a/b;
        }
        public static void main(String[] args) {
        int numerator[] = { 100,200,300,400};
        int denominator[] = {1,2,0,4};
        try {
            int result = divide(numerator[1],denominator[0]);
            System.out.println("result"); 
        } catch (ArithmeticException e) {
            System.out.println("error while dividing");
        }
        for(int i = 0;i < numerator.length;i++){
            divide(numerator[i],denominator[i]);
            try {
                int result=divide(numerator[i],denominator[i]);
                System.out.println(result);
                
            } catch (ArithmeticException e) {
                System.out.println("error msg" +e);
            }

        }
    }

    
}