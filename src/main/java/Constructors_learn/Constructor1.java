package Constructors_learn;

public class Constructor1 {
  int age;
  String name;
    final String college_name="Mega College";

    public Constructor1()
    {
        System.out.println("Enter the all deails: ");
    }

    public Constructor1(int age, String name)
    {
       this.age=age;
       this.name=name;
        System.out.println(name+" "+age+"  "+college_name);
    }

    public void mega()
    {
        System.out.println("Good mega well");
    }

    public static void main(String[] args) {
        Constructor1 s=new Constructor1(32, "Megavarnan");
        System.out.println(s.name+" "+s.age+"  "+s.college_name);


    }
}
