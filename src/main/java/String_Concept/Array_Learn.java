package String_Concept;

import java.util.Arrays;
import java.util.Iterator;

public class Array_Learn  {


   static int[] num={1,2,5,6,3,4};
    static int[] num1={1,2,5,6,3,4};
  static  String[] str={"Mega", "Mithran", "Sudha"};
    double[] dou={2,5,6};
static float[] flo={3,5,6};

    public static void main(String[] args) {
Arrays.sort(num);
        Arrays.sort(num1);
    boolean s= Arrays.equals(num, num1);
        System.out.println(s);
        System.out.println(str[0]);
        String ss=str[0];
char[] arrs=ss.toCharArray();
        System.out.println(arrs);
        System.out.println(ss.length());
        System.out.println(arrs.length);
    }


}
