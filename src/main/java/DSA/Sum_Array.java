package DSA;


import java.util.*;

public class Sum_Array {


    public static void main(String[] args) {

        int[] num={11,12,13,14,15};

        Map<Integer, Integer> list=new HashMap<>();
        for (int i = 0; i < num.length; i++) {
            int sum=0;
            int a = num[i];

            while(a>0) {
               sum+=a%10;
                a /= 10;
            }
           list.put(num[i], sum);
        }

        System.out.println(list);
        System.out.println( );




    }

}

