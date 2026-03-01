package Exception_learn;

import java.util.ArrayList;
import java.util.List;

public class LeranList extends test1{

   public List<test1> list;
    public List<test1> lists = new ArrayList<>();
    public LeranList(String empName, String empDep) {
        super(empName, empDep);
    }

  public void  addDetails(String empName, String empDep)
    {
            test1 obj=new LeranList(empName, empDep);
            lists.add(obj);
        System.out.println(lists);

    }

    @Override
    public void mega() {
        System.out.println("Mega");
    }

    @Override
    public void sudha() {
        System.out.println("Sudha");
    }

    @Override
    public String toString() {
        return "Name: "+ empName+" "+"Dep:" + empDep;
    }

    public static void main(String[] args) {
        LeranList ls=new LeranList("Mega", "Testing");
        LeranList ls1=new LeranList("Sudha", "Publishing");
        ls.addDetails("Mega", "Testing");
ls.addDetails("Sudha", "Publishing");
    }
}


abstract class test1
{
    public String empName, empDep;
   public test1(String empName, String empDep)
    {
this.empDep=empDep;
this.empName=empName;
    }
    public  abstract void mega();
    public abstract  void sudha();


}
