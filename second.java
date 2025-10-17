class Employee{
    //attributes
    int id;
    String name;
    int salary;
    int age;
    //method
    public void printDetails(){
        System.out.println("my name is " + name +"and my salary is " + salary);
    }
    public void setAge(int newAge){
        age = newAge;
    }
    int getage(){
    return age;
    }
    
}
public class second {
    public static void main(String[] args){
        Employee rahul = new Employee();
        rahul.id = 1254;
        rahul.name = "rahul";
        rahul.salary = 500000;
        System.out.println(rahul.id);
        System.out.println(rahul.salary);
        rahul.printDetails();
        rahul.setAge(25);
        System.out.println(rahul.getage());
        //second object(instance of class)
        Employee aamir = new Employee();
        aamir.id = 1232;
        aamir.name = "Aamir kahn";
        aamir.salary = 800000;
        aamir.age = 25;
      /*  System.out.println(aamir.id);
        System.out.println(aamir.name);
        System.out.println(aamir.salary);
        System.out.println(aamir.age);*/
        aamir.printDetails();
        aamir.setAge(55);
        System.out.println(aamir.getage());

    }
    
}