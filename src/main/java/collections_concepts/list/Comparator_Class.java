package collections_concepts.list;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Comparator_Class {
int age;
String name;
int salary;
    public Comparator_Class(int age, String name, int salary )
    {
        this.name=name;
        this.age=age;
        this.salary=salary;
    }
    @Override
    public String toString() {
        return "Name: "+name + " - Age: " + age + " - Salary: " + salary;
    }
    public static void main(String[] args) {


        List<Comparator_Class> list = Arrays.asList(
                new Comparator_Class(30, "Mega", 30000),
                new Comparator_Class(25, "Sudha", 25000),
                new Comparator_Class(28, "Raj", 28000),
                new Comparator_Class(28, "AAA", 28000)
        );
        Collections.sort(list, new Comparator<Comparator_Class>() {
            @Override
            public int compare(Comparator_Class o1, Comparator_Class o2) {
                return o1.name.compareTo(o2.name);
            }
        });
        Collections.sort(list, (a,b)->Integer.compare(a.age, b.age));
        System.out.println(list.reversed());
    }

}
