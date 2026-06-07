package dao;

public class DAOFactory {
    
    public static VehicleDAO getVehicleDAO() {
        return new VehicleDAOImpl();
    }
    
    public static UserDAO getUserDAO() {
        return new UserDAOImpl();
    }

    public static CompanyDAO getCompanyDAO() {
        return new CompanyDAOImpl();
    }
}
