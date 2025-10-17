import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;









public class queue {
    public static void main(String[] args) {
       /*  Queue<String>employee =new LinkedList<>();
        employee.add("rahul");
        employee.add("srivani");
        employee.add("nandhini");
        employee.offer("sowmya");
        System.out.println(employee);
        String topLevelElement = employee.peek();
        System.out.println(topLevelElement);
        employee.remove();
        System.out.println(employee);
        employee.poll();
        System.out.println(employee);*/

       // PriorityQueue
      /*  PriorityQueue<Integer>pq=new PriorityQueue<>();
       pq.add(54);
       pq.add(15);
       pq.add(14);
       pq.add(40);
       System.out.println(pq);
       pq.poll();
       System.out.println(pq);*/

       //deque
       Deque<Integer>numbers = new ArrayDeque<>();
       numbers.add(15);
        numbers.addFirst(35);
         numbers.addLast(5);
          numbers.add(55);
          System.out.println(numbers);
          numbers.removeFirst();
          numbers.removeLast();
          System.out.println(numbers);
        
          Iterator<Integer>itr = numbers.iterator();
        while (itr.hasNext()) {
        System.out.println(itr.next());
        }
        for(int num:numbers){
            System.out.println(numbers);
        }



        
    }
    
}