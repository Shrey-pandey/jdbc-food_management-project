import java.sql.*;
import java.util.Scanner;
import db.DatabaseConnection;
import model.Restaurant;
import dao.RestaurantDAO;
import model.NGO;
import dao.NGODAO;
import model.Donation;
import dao.DonationDAO;
import service.RestaurantService;
import service.NGOService;
import service.DonationService;

public class RestaurantApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection conn = DatabaseConnection.getConnection();

            int choice;

            do {

                System.out.println("\n===== MENU =====");
                System.out.println("1. Add Restaurant");
                System.out.println("2. View Restaurants");
                System.out.println("3. Update Restaurant");
                System.out.println("4. Delete Restaurant");
                System.out.println("5.ADD NGO");
                System.out.println("6.View NGO");
                System.out.println("7. Add Donation");
                System.out.println("8. View Donations");
                System.out.println("9. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();
                sc.nextLine(); // buffer clear

                switch (choice) {

                    case 1:
                        System.out.print("Enter restaurant name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter location: ");
                        String location = sc.nextLine();

                        RestaurantService restaurantService = new RestaurantService();
                        restaurantService.addRestaurant(name, location);

                        break;

                    case 2:
                        RestaurantService restaurantService2 = new RestaurantService();
                        restaurantService2.viewRestaurants();
                        break;
                    case 3:
                        System.out.print("Enter restaurant ID to update: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter new location: ");
                        String newLocation = sc.nextLine();

                        RestaurantService restaurantService3 = new RestaurantService();
                        restaurantService3.updateRestaurant(id, newName, newLocation);

                        break;
                    case 4:
                        System.out.print("Enter restaurant ID to delete: ");
                        int deleteId = sc.nextInt();
                        sc.nextLine();

                        RestaurantService restaurantService4 = new RestaurantService();
                        restaurantService4.deleteRestaurant(deleteId);

                        break;
                    case 5:
                        System.out.print("Enter NGO name: ");
                        String ngoName = sc.nextLine();

                        System.out.print("Enter city: ");
                        String city = sc.nextLine();

                        NGOService ngoService = new NGOService();
                        ngoService.addNGO(ngoName, city);

                        break;
                    case 6:
                        NGOService ngoService2 = new NGOService();
                        ngoService2.viewNGOs();

                        break;
                    case 7:
                        System.out.print("Enter Restaurant Name: ");
                        String restaurantName = sc.nextLine();

                        System.out.print("Enter NGO Name: ");
                        String ngoNameForDonation = sc.nextLine();

                        System.out.print("Enter Food Item: ");
                        String foodItem = sc.nextLine();

                        System.out.print("Enter Quantity: ");
                        String quantity = sc.nextLine();

                        System.out.print("Enter Donation Date (YYYY-MM-DD): ");
                        String donationDate = sc.nextLine();

                        DonationService donationService = new DonationService();
                        donationService.addDonation(
                                restaurantName,
                                ngoNameForDonation,
                                foodItem,
                                quantity,
                                donationDate
                        );

                        break;

                    case 8:
                        DonationService donationService2 = new DonationService();
                        donationService2.viewDonations();

                        break;
                    case 9:
                        System.out.println("👋 Exiting...");
                        break;


                    default:
                        System.out.println("❌ Invalid choice");
                }

            } while (choice != 9);

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}