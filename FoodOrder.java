import java.util.ArrayList;

public class FoodOrder {
    private String orderItems;
    private double totalAmount =0;
    public FoodOrder( String orderItems, double totalAmount){
        this.orderItems = orderItems;
        this.totalAmount = totalAmount;
    }

    public String getOrderItems() {
        return orderItems;
    }
    private ArrayList<FoodItem>orderedItems;

    public FoodOrder() {
        orderedItems = new ArrayList<>();
        totalAmount = 0;
    }
}
