package Generics.Learn;
import java.util.ArrayList;

public class Content <T extends Number>{
     T name;

     public void setName(T name){
         this.name=name;

     }
     ArrayList<Double> s=new ArrayList<>();
     public T getName(){
         return name;
     }
}
