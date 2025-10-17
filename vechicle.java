class Cars{
    //attributes
   private int wheel;
   private int light;
   private String color;
   private int size;
   private int speed;
   private String model;
public Cars(){
    this.wheel = 4;
    this.light = 2;
    this.color = "red";
    this.size = 5;
    this.speed = 0;
    this.model = "f1";
}
public int getWheel(){
    return wheel;

}
public void setWheel(int wheel){
    this.wheel = wheel;
}
public int getLight(){
    return light;
}
public void setLight(int light){
    this.light = light;

}
public String getColor(){
    return color;
}
public void setColor(String color){
    this.color = color;
    
}
public int getSize(){
    return size;
}
public void setSize(int size){
    this.size = size;
    
}
public int getSpeed(){
    return speed;
}
public void setSpeed(int speed){
    this.speed = speed;
    
}
public String getModel(){
    return model;
}
public void setModel(String model){
    this.model = model;
    
}
}
public class vechicle{
    public static void main(String[] args) {
        Cars ferrari = new Cars();
        ferrari.setWheel(4);
        ferrari.setLight(4);
        ferrari.setColor("red");
        ferrari.setSize(7);
        ferrari.setSpeed(180);
        ferrari.setModel("f1");
     System.out.println("car model:" + ferrari.getModel());
     System.out.println("car color:" + ferrari.getColor());
     System.out.println("car size:" + ferrari.getSize());
     System.out.println("car light:" + ferrari.getLight());
     System.out.println("car speed:" + ferrari.getSpeed());
     System.out.println("car wheel:" + ferrari.getWheel());

    }
    
}