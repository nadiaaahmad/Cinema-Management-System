public class Review {
    private int stars;
    private String comment;
    private Customer customer;
    public Review(int stars,
                  String comment,
                  Customer customer) {

        this.stars = stars;
        this.comment = comment;
        this.customer = customer;
    }
    public void displayReview() {
        System.out.println("Stars: " + stars);
        System.out.println("Comment: " + comment);
        System.out.println("By: " + customer.getName());
    }
}
