public class Oops1{
    String color;
    String price;
    Oops1(String color,String price){
        this.color=color;
        this.price=price;
    }
    
    
    //behaviour or methods
    void doorOpen(){
        System.out.println("door is open");
    }
    void doorClosed(){
        System.out.println("door is closed");
    }


    public static void main(String[] args) {
        Oops1 happyhome = new Oops1("red","90000");
       // happyhome.color="red";
        happyhome.doorClosed();
      //  happyhome.price=7000000;
      //  happyhome.IsGoodInterior=true;
    
        
        System.out.println(happyhome.color);
        System.out.println(happyhome.price);
        
        
        

    }
}