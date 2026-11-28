import java.sql.*;
public class EmployeeDAO {

    public boolean addEmployee(Employee e) throws SQLException {
        String query="insert into employees values(?,?,?,?)";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(query)) {
            ps.setInt(1,e.getId());
            ps.setString(2,e.getName());
            ps.setString(3,e.getDepartment());
            ps.setDouble(4,e.getSalary());
            return ps.executeUpdate()>0;
        }
    }

    public void viewEmployees() throws SQLException {
        String query="select * from employees";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery()) {
            while(rs.next()) {
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getDouble(4));
            }
        }
    }

    public void searchEmployee(int id) throws SQLException {
        String query="select * from employees where employee_id=?";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(query)) {
            ps.setInt(1,id);
            try(ResultSet rs=ps.executeQuery()) {
                if(rs.next()) {
                    System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getDouble(4));
                } else {
                    System.out.println("Employee not found");
                }
            }
        }
    }

    public boolean updateEmployee(int id,String name,String dept) throws SQLException {
        String query="update employees set employee_name=?,department=? where employee_id=?";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(query)) {
            ps.setString(1,name);
            ps.setString(2,dept);
            ps.setInt(3,id);
            return ps.executeUpdate()>0;
        }
    }

    public boolean updateSalary(int id,double salary) throws SQLException {
        String query="update employees set salary=? where employee_id=?";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(query)) {
            ps.setDouble(1,salary);
            ps.setInt(2,id);
            return ps.executeUpdate()>0;
        }
    }

    public boolean deleteEmployee(int id) throws SQLException {
        String query="delete from employees where employee_id=?";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(query)) {
            ps.setInt(1,id);
            return ps.executeUpdate()>0;
        }
    }

    public void displayDepartment(String dept) throws SQLException {
        String query="select * from employees where department=?";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(query)) {
            ps.setString(1,dept);
            try(ResultSet rs=ps.executeQuery()) {
                boolean found=false;
                while(rs.next()) {
                    found=true;
                    System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getDouble(4));
                }
                if(!found) {
                    System.out.println("No employees found");
                }
            }
        }
    }

    public void highestPaid() throws SQLException {
        String query="select * from employees where salary=(select max(salary) from employees)";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery()) {
            while(rs.next()) {
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getDouble(4));
            }
        }
    }

    public void averageSalary() throws SQLException {
        String query="select avg(salary) from employees";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(query);
            ResultSet rs=ps.executeQuery()) {
            if(rs.next()) {
                System.out.println("Average Salary: "+rs.getDouble(1));
            }
        }
    }
}