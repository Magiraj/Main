package Constructors_learn;

public class Constructor2 extends Constructor1{

    public Constructor2()
    {

                System.out.println("Enter the all deails 1: ");

    }

    public Constructor2(int i, String c) {
super(i,c);
        System.out.println(i+"   "+c);

    }
    public void mega()
    {
        super.mega();
        System.out.println("Good mega");
    }

    public static void main(String[] args) {

        Constructor2 m=new Constructor2(2, "Dhoni");
        m.mega();



    }

}
