public class forwardBackward {
     public static int forward(int n){
        //base case
        if(n==0){
            return 0;
        }
        return(n);
        
    }
    public static void main(String[] args) {
        int n = 10;
        for (int i = 0; i <= 10; i++) {
            
       System.out.println(forward(i));
    }
    
}
}