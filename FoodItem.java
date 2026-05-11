public class FoodItem {
    private String foodId;
    private String foodName;
    private int price;
    private String category;

    public FoodItem(String foodId, String foodName, int price, String category, String foodId1, String foodName1, int price1, String category1) {
        this.foodId = foodId1;
        this.foodName = foodName1;
        this.price = price1;
        this.category = category1;
    }

    public String getFoodId() {
        return foodId;
    }

    public int getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodId(String foodId){
        this.foodId = foodId;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public void setPrice(int price){
        this.price = price;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void displayFood() {
        System.out.println(foodName +
                " | Rs." + price +
                " | " + category);
    }
}






