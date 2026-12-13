import java.util.HashMap;

//hashmap should be import
//hashmap only contain two value one is (Key , Value)
// key was unique and Value has duplicate 


public class Hasmap {
    public static void main(String[] args){

        HashMap<String,Integer> fruits = new HashMap<>();
            fruits.put("Mango",123);
            fruits.put("Apple",90);
        fruits.put("Banana",90);
        fruits.put("Guava",90);

         fruits.remove("Guava");
        System.out.print(fruits);

        System.out.println(fruits.get("Mango"));
        System.out.println(fruits.containsKey("Mango"));

    }
}
