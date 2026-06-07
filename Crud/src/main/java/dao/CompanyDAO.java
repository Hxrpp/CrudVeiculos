package dao;

import model.Company;
import java.util.List;

public interface CompanyDAO {
    List<Company> findAll();
}
