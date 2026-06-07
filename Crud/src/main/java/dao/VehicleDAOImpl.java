package dao;

import model.Company;
import model.Vehicle;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAOImpl implements VehicleDAO {
    
    @Override
    public void insert(Vehicle vehicle) {
        String sql = "INSERT INTO vehicles (model, year, purchase_date, color, company_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, vehicle.getModel());
            stmt.setInt(2, vehicle.getYear());
            stmt.setDate(3, vehicle.getPurchaseDate());
            stmt.setString(4, vehicle.getColor());
            stmt.setInt(5, vehicle.getCompanyId());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Vehicle findById(int id) {
        String sql = "SELECT v.*, c.name as company_name FROM vehicles v " +
                     "LEFT JOIN companies c ON v.company_id = c.id WHERE v.id = ?";
        Vehicle vehicle = null;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                vehicle = new Vehicle(
                    rs.getInt("id"),
                    rs.getString("model"),
                    rs.getInt("year"),
                    rs.getDate("purchase_date"),
                    rs.getString("color"),
                    rs.getInt("company_id")
                );
                Company company = new Company(rs.getInt("company_id"), rs.getString("company_name"));
                vehicle.setCompany(company);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return vehicle;
    }

    @Override
    public List<Vehicle> findAll() {
        List<Vehicle> vehicles = new ArrayList<>();
        String sql = "SELECT v.*, c.name as company_name FROM vehicles v " +
                     "LEFT JOIN companies c ON v.company_id = c.id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Vehicle vehicle = new Vehicle(
                    rs.getInt("id"),
                    rs.getString("model"),
                    rs.getInt("year"),
                    rs.getDate("purchase_date"),
                    rs.getString("color"),
                    rs.getInt("company_id")
                );
                Company company = new Company(rs.getInt("company_id"), rs.getString("company_name"));
                vehicle.setCompany(company);
                vehicles.add(vehicle);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return vehicles;
    }

    @Override
    public void update(Vehicle vehicle) {
        String sql = "UPDATE vehicles SET model=?, year=?, purchase_date=?, color=?, company_id=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, vehicle.getModel());
            stmt.setInt(2, vehicle.getYear());
            stmt.setDate(3, vehicle.getPurchaseDate());
            stmt.setString(4, vehicle.getColor());
            stmt.setInt(5, vehicle.getCompanyId());
            stmt.setInt(6, vehicle.getId());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM vehicles WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
