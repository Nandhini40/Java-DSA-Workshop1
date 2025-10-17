import java.util.HashSet;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.TreeSet;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.Deque;
public class Collections {
    public static void main(String[] args) {
        //arraylist
     /*   ArrayList<Integer> number = new ArrayList<>();
        number.add(50);
        number.add(21);
        number.add(0);
        number.add(5);
        Iterator<Integer>itr = number.iterator();
        while (itr.hasNext()) {
        System.out.println(itr.next());
        for(int num:numbers){
            System.out.println(numbers);
        }

       
            
       
        } */

        //linkedlist
     /*   LinkedList<String>customers = new LinkedList<>();
        customers.add("sowmya");
        customers.add("srivani");
        customers.add("nandhini");
        System.out.println("customers: " + customers);
        customers.add(2, "supriya");
        System.out.println("customers:" + customers);
        String FirstCustomers = customers.getFirst();
        System.out.println("FirstCustomer:"+FirstCustomers);
        String LastCustomers = customers.getLast();
        System.out.println("LastCustomer:" +customers.getLast());
        System.out.println(customers.get(3));
        System.out.println(customers.set(1, "manisha"));
        System.out.println(customers.removeFirst());
        System.out.println(customers.removeLast());
        System.out.println(customers.remove("sowmya"));*/

      //hashset
       /* HashSet<String> uniqueAttendees = new HashSet<>();
        uniqueAttendees.add("sowmya");
        uniqueAttendees.add("nandhini");
        uniqueAttendees.add("srivani");
        uniqueAttendees.add("supriya");
        System.out.println(uniqueAttendees);
        System.out.println(uniqueAttendees.size());
        System.out.println(uniqueAttendees.contains("sowmya"));
        uniqueAttendees.remove("supriya");
        System.out.println(uniqueAttendees);
        for (String name: uniqueAttendees) {
            System.out.println(name);

            
        }
        uniqueAttendees.clear();
        System.out.println(uniqueAttendees);*/


        //linkedhashset
       /*  LinkedHashSet<String> uniqueAttendees = new LinkedHashSet<>();
        uniqueAttendees.add("sowmya");
        uniqueAttendees.add("srivani");
        uniqueAttendees.add("nandhini");
        uniqueAttendees.add("supriya");
        uniqueAttendees.add("hothri");
        uniqueAttendees.add("manisha");
        System.out.println(uniqueAttendees);
        System.out.println(uniqueAttendees.size());
        uniqueAttendees.remove("supriya");
        System.out.println(uniqueAttendees);
        for (String name: uniqueAttendees) {
            System.out.println(name);
        }*/


      
        
        //Tree set in collections
     /*   TreeSet<Integer>highScores = new TreeSet<>();
        highScores.add(100);
        highScores.add(50);
        highScores.add(23);
        highScores.add(11);
        highScores.add(29);
        System.out.println(highScores);

        System.out.println(highScores.first());
        System.out.println(highScores.last());

        //method to see lessthan any specifi element
        System.out.println(highScores.headSet(46));

        //method to see greaterthan any specifi element
        System.out.println(highScores.tailSet(46));*/


        //hashmap
/*HashMap<String , String> programmingTerms = new HashMap<>();
//add element
programmingTerms.put("java", "A high level,classbased,ooplanguage");
programmingTerms.put("python", "an interpreted,highlevel,general purpose language");
programmingTerms.put("sql", "a standard language for storing manipulation and retrival");
System.out.println(programmingTerms);
//update
programmingTerms.put("java", "only a programming language");
System.out.println(programmingTerms);

//get
System.out.println(programmingTerms.get("python"));

//contains key method
System.out.println(programmingTerms.containsKey("sql"));
//contain value
System.out.println(programmingTerms.containsValue("only a programming language"));
// remove
System.out.println(programmingTerms.remove("python"));
System.out.println(programmingTerms);
System.out.println(programmingTerms.size());
//iteration
//iteration over key
for(String key : programmingTerms.keySet()){
    System.out.println(key);
}
//values
for(String value: programmingTerms.values()){
    System.out.println(value);
    
}
for(Map.Entry<String, String> entry:programmingTerms.entrySet()) {
    System.out.println("Terms: " + entry.getkey() + "->defination:" +entry.getvalue());
    
    }
    programmingTerms.clear();
    System.out.println(programmingTerms);*/


    //linledhashmap
   /*  LinkedHashMap<String,String>configurations=new LinkedHashMap<>();
    configurations.put("theme", "dark");
    configurations.put("language", "english");
    configurations.put("notifications", "enabled");
    configurations.put("theme", "light");
    System.out.println(configurations);
    //(get),(remove),(itrate overkey,values and both)
    //get
System.out.println(configurations.get("theme"));
//remove
System.out.println(configurations.remove("language"));
//iteration over key
for(String key : configurations.keySet()){
    System.out.println(key);
}
//values
for(String value: configurations.values()){
    System.out.println(value);*/

    //treeemap
   /*  TreeMap<Integer,String>employeeDirectory = new TreeMap<>();
    employeeDirectory.put(109, "sowmya");
    employeeDirectory.put(103, "nandhini");
    employeeDirectory.put(105, "srivani");
    System.out.println(employeeDirectory);*/


   //queue
  /*  Queue<String>customerQueue = new LinkedList<>();
    customerQueue.add("john");
    customerQueue.add("jake");
    customerQueue.add("jay");
    customerQueue.add("jm");
    System.out.println(customerQueue);
//offer (preffered over add)
    customerQueue.offer("rahul");
    customerQueue.offer("raya");
    customerQueue.offer("ramya");
    System.out.println(customerQueue);

    //peek()
    System.out.println(customerQueue.peek());

//remove or poll (poll is mostly prefered)
customerQueue.poll();
customerQueue.remove();
System.out.println(customerQueue);
System.out.println(customerQueue.isEmpty());

//priority queue
/*PriorityQueue<Integer>numbers =new PriorityQueue<>();
numbers.offer(100);
numbers.offer(10);
numbers.offer(20);
numbers.offer(200);
while(!numbers.isEmpty()){
    System.out.println("polling :" +numbers.poll());
}*/

//example with custom objects and custom comparator
//(highest value = highestpriority)
/*PriorityQueue<Patient> emergencyRoom = new PriorityQueue<>((p1,p2) -> Integer.compare(p2.severity, p1.severity));
 emergencyRoom.offer(new Patient("john",3));
 emergencyRoom.offer(new Patient("jake",1));
 emergencyRoom.offer(new Patient("jay",5));
 while(!emergencyRoom.isEmpty()){
 System.out.println("Treating " + emergencyRoom.poll());   
    
}
    }
static class Patient{
    String name;
    int severity;
    public Patient(String name,int severity){
        this.name = name;
        this.severity = severity;
    }
    public String toString(){
        return "Patient[name=\""+ name + "\" , severity="+ severity + "]";
    }*/

    //deque
 /*   Deque<String> groceryList = new ArrayDeque<>();
     groceryList.addFirst("soap");
     groceryList.addFirst("sampoo");
     groceryList.addFirst("body mist");
     groceryList.addFirst("spray");
     groceryList.addFirst("body loation");
     System.out.println(groceryList);
     groceryList.removeFirst();
     groceryList.removeLast();
     System.out.println(groceryList);
     System.out.println(groceryList.peekFirst());
     System.out.println(groceryList.peekLast());

     // deque ->stack(push method is used as stack(lifo))
    /*  Deque<String>browserHistory = new ArrayDeque<>();
     browserHistory.push("google.com");
     browserHistory.push("youtube.com");
     browserHistory.push("stackoverflow.com");
     System.out.println(browserHistory);*/

     
}

}
