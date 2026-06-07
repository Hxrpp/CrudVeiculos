package controller;

import dao.CompanyDAO;
import dao.DAOFactory;
import dao.VehicleDAO;
import model.Company;
import model.Vehicle;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet(name = "VehicleController", urlPatterns = {"/vehicles", "/vehicles/new", "/vehicles/insert", "/vehicles/delete", "/vehicles/edit", "/vehicles/update"})
public class VehicleController extends HttpServlet {

    private VehicleDAO vehicleDAO;
    private CompanyDAO companyDAO;

    @Override
    public void init() {
        vehicleDAO = DAOFactory.getVehicleDAO();
        companyDAO = DAOFactory.getCompanyDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getServletPath();

        switch (action) {
            case "/vehicles/new":
                showNewForm(request, response);
                break;
            case "/vehicles/edit":
                showEditForm(request, response);
                break;
            case "/vehicles/delete":
                deleteVehicle(request, response);
                break;
            case "/vehicles":
            default:
                listVehicles(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getServletPath();

        switch (action) {
            case "/vehicles/insert":
                insertVehicle(request, response);
                break;
            case "/vehicles/update":
                updateVehicle(request, response);
                break;
            default:
                listVehicles(request, response);
                break;
        }
    }

    private void listVehicles(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<Vehicle> listVehicle = vehicleDAO.findAll();
        request.setAttribute("listVehicle", listVehicle);
        request.getRequestDispatcher("/vehicles.jsp").forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<Company> listCompany = companyDAO.findAll();
        request.setAttribute("listCompany", listCompany);
        request.getRequestDispatcher("/vehicle-form.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Vehicle existingVehicle = vehicleDAO.findById(id);
        List<Company> listCompany = companyDAO.findAll();
        
        request.setAttribute("vehicle", existingVehicle);
        request.setAttribute("listCompany", listCompany);
        request.getRequestDispatcher("/vehicle-form.jsp").forward(request, response);
    }

    private void insertVehicle(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String model = request.getParameter("model");
        int year = Integer.parseInt(request.getParameter("year"));
        Date purchaseDate = Date.valueOf(request.getParameter("purchaseDate")); // format yyyy-mm-dd
        String color = request.getParameter("color");
        int companyId = Integer.parseInt(request.getParameter("companyId"));

        Vehicle newVehicle = new Vehicle(0, model, year, purchaseDate, color, companyId);
        vehicleDAO.insert(newVehicle);
        response.sendRedirect(request.getContextPath() + "/vehicles");
    }

    private void updateVehicle(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String model = request.getParameter("model");
        int year = Integer.parseInt(request.getParameter("year"));
        Date purchaseDate = Date.valueOf(request.getParameter("purchaseDate"));
        String color = request.getParameter("color");
        int companyId = Integer.parseInt(request.getParameter("companyId"));

        Vehicle vehicle = new Vehicle(id, model, year, purchaseDate, color, companyId);
        vehicleDAO.update(vehicle);
        response.sendRedirect(request.getContextPath() + "/vehicles");
    }

    private void deleteVehicle(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        vehicleDAO.delete(id);
        response.sendRedirect(request.getContextPath() + "/vehicles");
    }
}
