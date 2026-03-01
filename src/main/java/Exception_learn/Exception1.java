package Exception_learn;

import javax.swing.text.DateFormatter;
import java.text.DateFormat;
import java.time.format.DateTimeFormatterBuilder;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Exception1 {

    public static void main(String[] args) {

        sample s=(a,b)-> System.out.println(a+b);
s.add(23,23);

sample sam=new sample() {
    @Override
    public void add(int a, int b) {
        System.out.println(a+b);
    }
};
sam.add(22,22);

        Consumer con=new Consumer() {
            @Override
            public void accept(Object o) {
                System.out.println("Hello " + o);
            }
        };
        con.accept("Mega");

        Supplier sup=new Supplier() {
            @Override
            public Object get() {
                return "I am good boy";
            }
        };
        System.out.println(sup.get());


        Function fun=(a)-> "Its a good name: "+ a;

        System.out.println( fun.apply("Mega"));

        Predicate<Integer> pre=(a)-> a%2==0;
        System.out.println(pre.test(9));

        String timestamp = String.valueOf(System.currentTimeMillis());
        System.out.println(timestamp);

        Runnable runs=()->
        {
            System.out.println("Run the file");
        };

        Thread th =new Thread(runs);
        th.start();
       // th.start();


    }
}


interface sample
{
    void add(int a, int b);
}