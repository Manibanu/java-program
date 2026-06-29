package comparableAndcomparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class cc {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(2);
        list.add(19);
        list.add(1);
        list.add(15);

      //  Collections.sort(list);
        //System.out.println(list);

//        Comparator<Integer> com=new Comparator<>() {
//
//           public int compare(Integer a,Integer b){
//
//                if(a%10>b%10){
//                    return 1;
//                }
//                return -1;
//            }
//
//        };

        Comparator<Integer> com=(a,b)->a%10>b%10 ? 1:-1; //lamda express
        Collections.sort(list,com);
        System.out.println(list);
    }
}
