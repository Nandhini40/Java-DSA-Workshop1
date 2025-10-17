//collections list -- > arraylist
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
public class collectionDemo{
    public static void main(String[] args) {
        //ArrayList<String> shoppingCart = new ArrayList<>();//
        /*System.out.println(" shopping cart: " + shoppingCart);
        //add methods
        shoppingCart.add("shirt");
        shoppingCart.add("pants");
        shoppingCart.add("shoes");
        shoppingCart.add("jackets");
        shoppingCart.add("jeans");
        System.out.println(" shopping cart: " + shoppingCart);
        //get method is used to get the value from a particular index
        System.out.println(shoppingCart.get(2));
        //set method is used to upadate the value in the code 
        shoppingCart.set(1, "Black shirt");
        System.out.println(" shopping cart: " + shoppingCart);
        //delete
        shoppingCart.remove(3);
        System.out.println(" shopping cart: " + shoppingCart);
        //contains
        System.out.println(shoppingCart.contains("jeans"));
        //is empty
        System.out.println(shoppingCart.isEmpty());
        }
}*/
ArrayList<String> fruits = new ArrayList<>();
fruits.add("Banana");
fruits.add("apple");
fruits.add("mango");
fruits.add("orange");
Collections.sort(fruits);
System.out.println("sorted fruits:"+fruits);
int indexOfBanana = Collections.binarySearch(fruits,"Banana");
System.out.println(indexOfBanana);
Iterator<String> fruitItrator = fruits.iterator();
while(fruitItrator.hasNext()){
    String fruit = fruitItrator.next();
    System.out.println("fruit:"+fruit);
    if(fruit.equals("Banana")){
        fruitItrator.remove();
    }
}
    }
}