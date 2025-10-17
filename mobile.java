class Cellphone{
    //attributes
    String brandname;
    String model;
    //method
   public void printDetails(){
    System.out.println("the phone is ringing");
   }
   public void printDetails1(){
    System.out.println("phone is vibrating");
   }
}
public class mobile {
    public static void main(String[] args) {
       Cellphone p = new Cellphone();
       p.brandname = "samsung";
       p.model = "s21";
       System.out.println(p.brandname);
       System.out.println(p.model);
       p.printDetails();
       p.printDetails1();
    }
    
}