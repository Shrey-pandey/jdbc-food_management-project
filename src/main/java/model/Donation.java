package model;

public class Donation {

    private int id;
    private int restaurantId;
    private int ngoId;
    private String foodItem;
    private String quantity;
    private String donationDate;

    public Donation() {
    }

    public Donation(int id, int restaurantId, int ngoId,
                    String foodItem, String quantity, String donationDate) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.ngoId = ngoId;
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.donationDate = donationDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public int getNgoId() {
        return ngoId;
    }

    public void setNgoId(int ngoId) {
        this.ngoId = ngoId;
    }

    public String getFoodItem() {
        return foodItem;
    }

    public void setFoodItem(String foodItem) {
        this.foodItem = foodItem;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getDonationDate() {
        return donationDate;
    }

    public void setDonationDate(String donationDate) {
        this.donationDate = donationDate;
    }
}
