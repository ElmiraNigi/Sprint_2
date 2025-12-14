package service;

import model.Food;

public class ShoppingCart {
    private double totalPriceWithoutDiscount = 0;
    private double totalPriceWithDiscount = 0;
    private double valueDiscount = 0;
    private double totalPriceWithoutDiscountVegitarian = 0;

    private Food[] myShoppingCartFood;

   public ShoppingCart(Food[] myShoppingCartFood) {
        this.myShoppingCartFood = myShoppingCartFood;
    }

    public double getShoppingCartWithoutDiscount() {
       for (int i=0; i < myShoppingCartFood.length; i++) {
           totalPriceWithoutDiscount = totalPriceWithoutDiscount + (myShoppingCartFood[i].getAmount() * myShoppingCartFood[i].getPrice());
        }
        return totalPriceWithoutDiscount;
    }

    public double getShoppingCartWithDiscount() {
       for (int i=0; i < myShoppingCartFood.length; i++) {
           valueDiscount = myShoppingCartFood[i].getDiscount();
           if (valueDiscount !=  0) {
               totalPriceWithDiscount = totalPriceWithDiscount + ((myShoppingCartFood[i].getPrice() * myShoppingCartFood[i].getAmount()) * (valueDiscount/ 100));
           }
           else {
               totalPriceWithDiscount = totalPriceWithDiscount + (myShoppingCartFood[i].getAmount() * myShoppingCartFood[i].getPrice());
           }
       }
       return totalPriceWithDiscount;
    }

    public double getShoppingCartWithoutDiscountVegitarian() {
       for (int i=0; i < myShoppingCartFood.length; i++) {
           if (myShoppingCartFood[i].getIsVegetarian() == true) {
               totalPriceWithoutDiscountVegitarian = totalPriceWithoutDiscountVegitarian + (myShoppingCartFood[i].getAmount() * myShoppingCartFood[i].getPrice());
           }
       }
       return totalPriceWithoutDiscountVegitarian;
    }

}