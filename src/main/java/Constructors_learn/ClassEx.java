package Constructors_learn;

import java.util.*;
import java.util.stream.Collectors;

public class ClassEx{

    public static void main(String[] args) {

        //MegaInter c=(a,b)-> System.out.println(a+b);
       // c.add(10, 20);

        int[] arr={223, 150, 300, 600, 207};
        int[] arr1={4,5,6,7};
        Set<Integer> set=new LinkedHashSet<>();
        for(int a:arr)
        {
            set.add(a);
        }
List<Integer> list=new LinkedList<>(set);
        Collections.sort(list);
        //System.out.println(list.get(list.size()-2));
        List<Integer> collect = list.stream().filter((a) -> a >= 300).collect(Collectors.toList());
        System.out.println(collect);
    }
}
