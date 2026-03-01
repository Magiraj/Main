package collections_concepts.list;

import java.util.*;

public class List_Learn {

    public static void main(String[] args) {

Map<String, Integer> map=new TreeMap<>();
       map.put("Mega", 1000);
       map.put("Sudha", 300);
        map.put("Mithran", 2000);
        map.put("Raj", 100);
List<Map.Entry<String, Integer>> list=new LinkedList<>(map.entrySet());

        Collection<Integer> values = map.values();
      Set<String> s=  map.keySet();

        Collections.sort(list, (a,b)->a.getKey().compareTo(b.getKey()));
        System.out.println(list);

    }

}
