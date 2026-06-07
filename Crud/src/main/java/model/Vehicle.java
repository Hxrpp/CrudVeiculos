package model;

import java.sql.Date;

public class Vehicle {
    private int id;
    private String model;
    private int year;
    private Date purchaseDate;
    private String color;
    private int companyId;
    
    // For display purposes, to show the company name
    private Company company;

    public Vehicle() {}

    public Vehicle(int id, String model, int year, Date purchaseDate, String color, int companyId) {
        this.id = id;
        this.model = model;
        this.year = year;
        this.purchaseDate = purchaseDate;
        this.color = color;
        this.companyId = companyId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(Date purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}
