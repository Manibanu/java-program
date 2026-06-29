package Generics.Learn;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Content<Double> c=new Content<>();
        c.setName(10.1235);
        System.out.println(c.getName());

        Content<Double> c1=new Content<>();
        c1.setName(1.0);
        System.out.println(c1.getName());

        Items<String,Double,Boolean>i=new Items<>("Banana",10.3,true);
        System.out.println(i.getName()+" "+i.getB()+" "+i.getD());
    }
}
