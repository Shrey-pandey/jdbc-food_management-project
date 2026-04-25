package service;

import dao.RestaurantDAO;
import model.Restaurant;

public class RestaurantService {

    private RestaurantDAO restaurantDAO = new RestaurantDAO();

    public void addRestaurant(String name, String location) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("❌ Restaurant name cannot be empty!");
            return;
        }

        if (location == null || location.trim().isEmpty()) {
            System.out.println("❌ Location cannot be empty!");
            return;
        }

        Restaurant restaurant = new Restaurant();
        restaurant.setName(name);
        restaurant.setLocation(location);

        restaurantDAO.addRestaurant(restaurant);
    }
    public void viewRestaurants() {
        restaurantDAO.viewRestaurants();
    }
    public void updateRestaurant(int id, String newName, String newLocation) {

        if (newName == null || newName.trim().isEmpty()) {
            System.out.println("❌ New restaurant name cannot be empty!");
            return;
        }

        if (newLocation == null || newLocation.trim().isEmpty()) {
            System.out.println("❌ New location cannot be empty!");
            return;
        }

        restaurantDAO.updateRestaurant(id, newName, newLocation);
    }
    public void deleteRestaurant(int id) {

        if (id <= 0) {
            System.out.println("❌ Invalid Restaurant ID!");
            return;
        }

        restaurantDAO.deleteRestaurant(id);
    }
}