class Employee1{
   private int id;
   private String name;
    //setter
    public void setId(int newId){
        id = newId;
    }
    public void setName(String newName){
        name = newName;
    }
    //getter
    public int getId(){
        return id;
    }
     public String getName(){
         return name;
        
    }
    }

    public class office {
    public static void main(String[] args){
        Employee1 e1 = new Employee1();
        e1.setId(1254);
        e1.setName("jake");
        System.out.println(e1.getId());
        System.out.println(e1.getName());
    }
}