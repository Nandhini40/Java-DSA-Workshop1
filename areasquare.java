class Square{
    //attributes
    int side;
    //method
    public int getArea() {
        return side*side;
    }
    public int getPerimeter(){
        return 4*side;
    }
}
public class areasquare {
    public static void main(String[] args) {
        Square s = new Square();
        s.side = 4;
        System.out.println("area of square is :" + s.getArea()  );
        System.out.println("perimeter of square is :" + s.getPerimeter());

    }
    
}