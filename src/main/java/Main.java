import model.Apple;
import model.Food;
import model.Meat;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Food meat = new Meat(5,100);
        Food appleRed = new Apple(10, 50, "red");
        Food appleGreen = new Apple(8, 60, "green");

        Food[] myFood = new Food[3];
        myFood[0]  = meat;
        myFood[1]  = appleRed;
        myFood[2]  = appleGreen;

        ShoppingCart myFoodShoppingCart = new ShoppingCart(myFood);

        System.out.println("Общая сумма товаров без скидки равна " + myFoodShoppingCart.getShoppingCartWithoutDiscount());
        System.out.println("Общая сумма товаров со скидкой равна " + myFoodShoppingCart.getShoppingCartWithDiscount());
        System.out.println("Сумма всех вегетарианских продуктов без скидки равна " + myFoodShoppingCart.getShoppingCartWithoutDiscountVegitarian());
    }
}