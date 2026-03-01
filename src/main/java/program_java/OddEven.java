package program_java;

public class OddEven {

  public static void  oddOrEven(int num)
    {
        for (int i = 0; i < num; i++) {

            if(i%2==0)
            {
                System.out.println("Its Even Number: "+ num);
                break;
            }
            else if(i%2==1)
            {
                System.out.println("Its odd Number"+ i);
                break;
            }
        }
    }

    public static void main(String[] args) {
        oddOrEven(11);
    }

}
