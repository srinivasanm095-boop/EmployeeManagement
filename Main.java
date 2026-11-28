import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        EmployeeService service=new EmployeeService();

        while(true) {
            try {
                System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
                System.out.println("1. Add Employee");
                System.out.println("2. View All Employees");
                System.out.println("3. Search Employee");
                System.out.println("4. Update Employee Details");
                System.out.println("5. Update Employee Salary");
                System.out.println("6. Delete Employee");
                System.out.println("7. Display Employees by Department");
                System.out.println("8. Display Highest Paid Employee");
                System.out.println("9. Display Average Salary");
                System.out.println("10. Exit");
                System.out.println("Enter Your Choice:");

                int choice=sc.nextInt();
                sc.nextLine();

                switch(choice) {
                    case 1:
                        System.out.println("Enter Employee ID:");
                        int id=sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter Employee Name:");
                        String name=sc.nextLine();
                        System.out.println("Enter Department:");
                        String dept=sc.nextLine();
                        System.out.println("Enter Salary:");
                        double salary=sc.nextDouble();
                        service.add(new Employee(id,name,dept,salary));
                        break;

                    case 2:
                        service.view();
                        break;

                    case 3:
                        System.out.println("Enter Employee ID:");
                        service.search(sc.nextInt());
                        break;

                    case 4:
                        System.out.println("Enter Employee ID:");
                        id=sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter New Name:");
                        name=sc.nextLine();
                        System.out.println("Enter New Department:");
                        dept=sc.nextLine();
                        service.update(id,name,dept);
                        break;

                    case 5:
                        System.out.println("Enter Employee ID:");
                        id=sc.nextInt();
                        System.out.println("Enter New Salary:");
                        salary=sc.nextDouble();
                        service.updateSalary(id,salary);
                        break;

                    case 6:
                        System.out.println("Enter Employee ID:");
                        service.delete(sc.nextInt());
                        break;

                    case 7:
                        System.out.println("Enter Department:");
                        dept=sc.nextLine();
                        service.department(dept);
                        break;

                    case 8:
                        service.highestPaid();
                        break;

                    case 9:
                        service.averageSalary();
                        break;

                    case 10:
                        System.out.println("Thank You!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid Choice");
                }

            } catch(InputMismatchException e) {
                System.out.println("Invalid input. Enter correct values.");
                sc.nextLine();
            } catch(SQLException e) {
                System.out.println("Database Error: "+e.getMessage());
            }
        }
    }
}