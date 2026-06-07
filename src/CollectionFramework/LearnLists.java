package CollectionFramework;

import java.util.ArrayList;

public class LearnLists {
    public static void main(String[] args) {
      /*  ArrayList<String> list=new ArrayList<>(10);
        list.add("Beat it");
        list.add("despacito");
        list.add("Gangam Style");=
        list.add("Kolaveri DI");
        list.add("Hips Don't Lie");

        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }
        for(String s:list){
            System.out.println(s);
        }
        System.out.println(list);
        System.out.println(list.remove(3));
        System.out.println(list);
        System.out.println(list.set(2,"Barbie"));//set is update new song
        System.out.println(list);
        System.out.println(list.contains("Barbie"));*/


        ArrayList <String> list=new ArrayList<>(10);
        list.add("Kalki");
        list.add("Pushpa");
        list.add("Devara");
        list.add("Game Changer");
        list.add("RRR");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        for(String s:list){
            System.out.println(s);
        }
        System.out.println(list);
        System.out.println(list.remove(2));
        System.out.println(list);
        System.out.println(list.set(3,"Salaar"));
        System.out.println(list);
        System.out.println(list.contains("Salaar"));
    }
}
