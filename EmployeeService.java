import java.sql.*;
public class EmployeeService {
    EmployeeDAO dao=new EmployeeDAO();

    public void add(Employee e) throws SQLException {
        if(dao.addEmployee(e)) {
            System.out.println("Employee added successfully");
        }
    }

    public void view() throws SQLException {
        dao.viewEmployees();
    }

    public void search(int id) throws SQLException {
        dao.searchEmployee(id);
    }

    public void update(int id,String name,String dept) throws SQLException {
        if(dao.updateEmployee(id,name,dept)) {
            System.out.println("Employee updated successfully");
        } else {
            System.out.println("Employee not found");
        }
    }

    public void updateSalary(int id,double salary) throws SQLException {
        if(dao.updateSalary(id,salary)) {
            System.out.println("Salary updated successfully");
        } else {
            System.out.println("Employee not found");
        }
    }

    public void delete(int id) throws SQLException {
        if(dao.deleteEmployee(id)) {
            System.out.println("Employee deleted successfully");
        } else {
            System.out.println("Employee not found");
        }
    }

    public void department(String dept) throws SQLException {
        dao.displayDepartment(dept);
    }

    public void highestPaid() throws SQLException {
        dao.highestPaid();
    }

    public void averageSalary() throws SQLException {
        dao.averageSalary();
    }
}