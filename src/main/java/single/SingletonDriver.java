package single;

public class SingletonDriver {

    private static SingletonDriver instance ;
private SingletonDriver()
{

}

    public static SingletonDriver getInstance() {

      if(instance==null)
      {
          instance=new SingletonDriver();
      }
        return instance;
    }

  public static void  closedriver()
    {
        if(instance!=null)
        {
            instance=null;
            System.out.println("Driver closed.");
        }
    }

    public static void main(String[] args) {
        SingletonDriver instance1 = SingletonDriver.getInstance();
        SingletonDriver instance2 = SingletonDriver.getInstance();
        System.out.println(instance1);
        System.out.println(instance2);
    }
}
