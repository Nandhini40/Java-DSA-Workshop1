public class House{

    //properties
    String color;
    int price;
    boolean isGoodInterior;
    //behaviours,method
    void dooropen(){
    System.out.println("door is opened");
    }
    void doorclose(){
    System.out.println("door is closed");
    }
    public static void main(String[] args) {
    House house_1 = new House();
    house_1.color = "red";
    house_1.dooropen();
    System.out.println(house_1.color);
    }
    


}