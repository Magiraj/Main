import static java.awt.SystemColor.text;

public class MainClass {

    public static void main(String[] args) {
        Shop shop1 = ShopFactory.getShop("Pizza");
        System.out.println(shop1.prepare());

        Shop shop2 = ShopFactory.getShop("Burger");
        System.out.println(shop2.prepare());
    }


}

interface Shop
{
    String prepare();
}

class Pizza implements Shop {

    @Override
    public String prepare() {

        return "Pizza is Preparing";
    }
}

class Burger implements Shop{


    @Override
    public String prepare() {
        return "Burger is Preparing";
    }
}

class ShopFactory
{

  public static Shop getShop(String type)
  {
if(type.equalsIgnoreCase("Pizza"))
{
    return new Pizza();
}
else if(type.equalsIgnoreCase("Burger"))
  {
      return new Burger();
  }
return null;
  }

}