class Employeee {
    int id;
    String name;
    int salary;

    Employeee(String newName ,int newId,int newSalary) {
        name = newName;
        id = newId;
        salary = newSalary;
    }
    
}
public class parameterconstructor {
    public static void main(String[] args) {
        Employeee e = new Employeee("rahul",512,5000000);
        Employeee e1 = new Employeee("aamir",413 , 800000);
        System.out.println(e.name);
        System.out.println(e1.name);
    }
    
}