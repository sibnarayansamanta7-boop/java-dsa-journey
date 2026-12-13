import java.util.ArrayList;

// for generics besically we use cloone arraylist
//1--<T> type parameter
//2--<String,int.....> type  argument
//only these two thing use in generics

public class Generics {
    public static void main(String[] args){
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Mango");
        fruits.add("Apple");
        System.out.println(fruits);

        Book<Integer,String> book = new Book<>(1500,"Rich Dad");
        System.out.print(book.getName());
        System.out.print(book.getPrice());
    }
}
class Book<T,U>{

    T price;
    U Name;
Book(T price , U Name){
        this.price=price;
        this.Name = Name;

    }

       public T getPrice(){
        return this.price;
       }

       public U getName(){
    return this.Name;
       }



}