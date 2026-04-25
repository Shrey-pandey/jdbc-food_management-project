package service;

import dao.DonationDAO;

public class DonationService {

    private DonationDAO donationDAO = new DonationDAO();

    public void addDonation(String restaurantName,
                            String ngoName,
                            String foodItem,
                            String quantity,
                            String donationDate) {

        if (restaurantName == null || restaurantName.trim().isEmpty()) {
            System.out.println("❌ Restaurant name cannot be empty!");
            return;
        }

        if (ngoName == null || ngoName.trim().isEmpty()) {
            System.out.println("❌ NGO name cannot be empty!");
            return;
        }

        if (foodItem == null || foodItem.trim().isEmpty()) {
            System.out.println("❌ Food item cannot be empty!");
            return;
        }

        if (quantity == null || quantity.trim().isEmpty()) {
            System.out.println("❌ Quantity cannot be empty!");
            return;
        }

        if (donationDate == null || donationDate.trim().isEmpty()) {
            System.out.println("❌ Donation date cannot be empty!");
            return;
        }

        donationDAO.addDonation(
                restaurantName,
                ngoName,
                foodItem,
                quantity,
                donationDate
        );
    }

    public void viewDonations() {
        donationDAO.viewDonations();
    }
}