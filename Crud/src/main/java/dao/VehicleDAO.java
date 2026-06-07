package dao;

import model.Vehicle;
import java.util.List;

public interface VehicleDAO {
    void insert(Vehicle vehicle);
    Vehicle findById(int id);
    List<Vehicle> findAll();
    void update(Vehicle vehicle);
    void delete(int id);
}
