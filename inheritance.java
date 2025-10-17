class Vehicle{
    String modelName;
    int price;
    public void getFuel(){
        System.out.println("fuel is required!!!!!!");
    
    }
    public void getStart(){
        System.out.println("start");
    
    }
    public void getStop(){
        System.out.println("stop");
    }
}

class car extends Vehicle{
    String color;
    public void carDetails(){
        System.out.println(this.modelName + "color is " + this.color + "and the price is " + this.price);
    }
    }
class Tesla extends car{
}

public class inheritance{
  public static void main(String[] args){
    Vehicle BMW = new Vehicle();
    BMW.price = 1000000;
    BMW.modelName = "Toyota";
    BMW.getFuel();
    BMW.getStart();
    BMW.getStop();
    System.out.println(BMW.price);
    System.out.println(BMW.modelName);
    Tesla t1 = new Tesla();
    t1.color="black";
    t1.modelName= "benz";
    t1.getFuel();
    System.out.println(t1.color);
    System.out.println(t1.modelName);
}
}