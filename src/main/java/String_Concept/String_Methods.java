package String_Concept;

import java.util.Arrays;

public class String_Methods {

    public static void main(String[] args) {
        //String is meant by characters of sequence
        //Declare 1.Literal 2. New keyword

        //Example: Literal
        String name="Megavarnan";
        String name1="Megavarnan";
      char ch=name.charAt(0);
    String sub=name.substring(4);
    String subt=name.substring(0, 6);
    int comp=name.compareTo(name1);
    boolean bo=name.contains("Mega");
    boolean boo1=name.equals(name1);
        //Similarway equalsIgnoreCase
        CharSequence charSequence = name.subSequence(0, 4);
        System.out.println(ch);
        System.out.println(sub);
        System.out.println(subt);
        System.out.println(comp);
        System.out.println(bo);
        System.out.println(boo1);
        System.out.println(charSequence);

//=========================================================================================================================================================

//StringBuffer is class
        //StringBuffer is thread safe
        //Its Syncchronized
        //using Multithreaded environment
        StringBuffer[] arr=new StringBuffer[3];
        arr[0] = new StringBuffer("Hello");
        arr[1] = new StringBuffer("Java");
        arr[2] = new StringBuffer("World");
        System.out.println(Arrays.toString(arr));
        //StringBuffer Methods
        //append added last
        //insert() insert the specfic index
        //replace()
        StringBuffer hellos = arr[0].replace(0, 5, "Hellos");
        System.out.println(hellos);
        arr[0].deleteCharAt(0);

    }
}
