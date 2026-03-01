package pattern_learn;

public class BilderPattern {

    public static void main(String[] args) {
        Test1 test= new Test2().setName("Mega").getTest1();
        System.out.println(test);
    }

}

class Test1
{
    private String name;
    private int age;
    private String position;

    public Test1(String name, int age, String position)
    {
        this.name=name;
        this.age=age;
        this.position=position;
    }

    @Override
    public String toString() {
        return "test1{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", position='" + position + '\'' +
                '}';
    }
}

class Test2{

    private String name;
    private int age;
    private String position;
    public Test2 setPosition(String position) {
        this.position = position;
        return this;
    }

    public Test2 setAge(int age) {
        this.age = age;
        return this;
    }

    public Test2 setName(String name) {
        this.name = name;
        return this;
    }

   public Test1 getTest1()
    {
return new Test1(name, age, position);
    }

}