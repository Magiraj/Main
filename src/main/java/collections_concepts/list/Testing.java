package collections_concepts.list;

public class Testing {

 public static void  armstron(int num)
    {
int rev=0;
       while(num>0)
       {
           int temp=num%10;
rev+=(temp*temp*temp);
num=num/10;
       }
        System.out.println(rev);
    }
public static void numberReverse(int num)
{

    int rev=0;
    while(num>0)
    {
int temp=num%10;
rev=(rev*10)+temp;
num=num/10;
    }
    System.out.println(rev);
}

public static void fib(int num)
{
    int first=0, second=1;
    System.out.print(first+" "+second+" ");
    for (int i = 2; i <= num; i++) {

int next= first+second;
        System.out.print(next+ " ");
        first=second;
        second=next;


    }
}
public static void fact(int num)
{

    int facts=1;
    for (int i = 1; i <= num; i++) {
        facts=facts*i;
    }
    System.out.println(facts);
}
public static int fibanoci(int num)
{
    if(num==1)
    {
        return 1;
    }
    else if(num==0){
        return 0;
    }

    return fibanoci(num-1)+fibanoci(num-2);

}
    public static void main(String[] args) {


       //armstron(153);
       // numberReverse(123);
       // fib(5);
      /*  int num=5;

        for (int i = 0; i <= num; i++) {
          int s=  fibanoci(i);
            System.out.println(s);
        }*/

       fact(5);
        fact(6);
        fact(3);





    }



}
