package Generics.Learn;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Content<String> c=new Content<>();
        c.setName("Bhanu");
        System.out.println(c.getName());
        Items<String,Double,Boolean>i=new Items<>("Banana",10.3,true);
        System.out.println(i.getName()+" "+i.getB()+" "+i.getD());
    }
}
