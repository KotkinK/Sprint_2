package service;

import model.Food;

public class ShoppingCart {

    private Food[] food;

    public ShoppingCart(Food[] food){
        this.food = new Food[food.length];

        for(int i = 0; i < food.length; i++){
            this.food[i] = food[i];
        }
    }

    /**
     * Цена без скидки
     */
    public double getFoodPriceWithoutDiscount(){

        double sum = 0;

        for(Food food : this.food){
            sum += food.getPrice() * food.getAmount();
        }

        return sum;
    }

    /**
     * Цена со скидкой
     */
    public double getFoodPriceWithDiscount(){

        double sum = 0;

        for(Food food : this.food){
            sum += food.getPrice() * (1 - food.getDiscount()) * food.getAmount();
        }

        return sum;
    }

    /**
     * Цена вегетарианских без скидки
     */
    public double getVegetarianFoodPriceWithoutDiscount(){
        double sum = 0;
        for(Food food : this.food){

            if (food.isVegetarian()){
                sum += food.getPrice() * food.getAmount();
            }
        }

        return sum;
    }
}
