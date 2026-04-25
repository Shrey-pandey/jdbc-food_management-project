package service;

import dao.NGODAO;
import model.NGO;

public class NGOService {

    private NGODAO ngoDAO = new NGODAO();

    public void addNGO(String name, String city) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("❌ NGO name cannot be empty!");
            return;
        }

        if (city == null || city.trim().isEmpty()) {
            System.out.println("❌ City cannot be empty!");
            return;
        }

        NGO ngo = new NGO();
        ngo.setName(name);
        ngo.setCity(city);

        ngoDAO.addNGO(ngo);
    }

    public void viewNGOs() {
        ngoDAO.viewNGOs();
    }
}
