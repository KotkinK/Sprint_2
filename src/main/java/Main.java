import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {

    public static void main (String[] args){

        Food meat = new Meat(5, 100);
        Food redApple = new Apple(10, 50, Colour.RED);
        Food greenApple = new Apple(8, 60, Colour.GREEN);

        Food[] food = {meat, redApple, greenApple};

        ShoppingCart shoppingCart = new ShoppingCart(food);

        System.out.println("Общая сумма товаров без скидки:");
        System.out.println(shoppingCart.getFoodPriceWithoutDiscount());

        System.out.println("\nОбщая сумма товаров со скидкой:");
        System.out.println(shoppingCart.getFoodPriceWithDiscount());

        System.out.println("\nСумма всех вегетарианских товаров без скидки");
        System.out.println(shoppingCart.getVegetarianFoodPriceWithoutDiscount());

        //ssh-ed25519 AAAAC3NzaC1lZDI1NTE5AAAAIGvdS4VbYan4P5Q3vwgisMZD/rt6olTqvJaIz/ByyVXA kotkinn.k@gmail.com

    }
}
