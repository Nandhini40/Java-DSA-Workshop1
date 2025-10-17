class GrandFather{
    public void info(){
        System.out.println("Iam the parent class");
    }
}
class Father extends GrandFather{
    public void info(){
        System.out.println("Iam the child class");
    }
}
public class methodOverriding {
    public static void main(String[] args) {
        Father f1 = new Father();
        f1.info();
        GrandFather g1 = new GrandFather();
        g1.info();
    }
    
}