import java.sql.*;
import java.util.*;

class DBConnection{
    static String url="jdbc:mysql://localhost:3306/company_db";
    static String username="root";
    static String password="mysql@123Karanam";

    public static Connection DBC(){
        try{
            Connection con=DriverManager.getConnection(url,username,password);
            System.out.println("Database Connected!");
            return con;
        }
        catch(Exception e){
            System.out.println("Error!");
            return null;
        }
    }
}

public class EmployeeManagementSystem{
    public static void addEmployee(){
        try{
            Scanner sc=new Scanner(System.in);
            Connection con=DBConnection.DBC();
            System.out.print("Enter Employee ID: ");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Employee Name: ");
            String name=sc.nextLine();
            System.out.print("Enter Designation: ");
            String designation=sc.nextLine();
            System.out.print("Enter Department: ");
            String department=sc.nextLine();
            System.out.print("Enter Salary: ");
            double salary=sc.nextDouble();
            String query="insert into employees values(?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setString(3,designation);
            ps.setString(4,department);
            ps.setDouble(5,salary);
            ps.executeUpdate();
            System.out.println("Employee Added Successfully");
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void viewEmployees(){
        try{
            Connection con=DBConnection.DBC();
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("select * from employees");
            while(rs.next()){
                System.out.println(
                    rs.getInt("employee_id")+" "+
                    rs.getString("employee_name")+" "+
                    rs.getString("designation")+" "+
                    rs.getString("department")+" "+
                    rs.getDouble("salary")
                );
            }
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void updateEmployee(){
        try{
            Scanner sc=new Scanner(System.in);
            Connection con=DBConnection.DBC();
            System.out.print("Enter Employee ID: ");
            int id=sc.nextInt();
            System.out.print("Enter New Salary: ");
            double salary=sc.nextDouble();
            String query="update employees set salary=? where employee_id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setDouble(1,salary);
            ps.setInt(2,id);
            ps.executeUpdate();
            System.out.println("Employee Updated Successfully");
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void deleteEmployee(){
        try{
            Scanner sc=new Scanner(System.in);
            Connection con=DBConnection.DBC();
            System.out.print("Enter Employee ID: ");
            int id=sc.nextInt();
            String query="delete from employees where employee_id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,id);
            ps.executeUpdate();
            System.out.println("Employee Deleted Successfully");
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        DBConnection.DBC();
        while(true){
            System.out.println("\n1.Add Employee");
            System.out.println("2.View Employees");
            System.out.println("3.Update Employee");
            System.out.println("4.Delete Employee");
            System.out.println("5.Exit");
            System.out.print("Enter Choice: ");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    updateEmployee();
                    break;
                case 4:
                    deleteEmployee();
                    break;
                case 5:
                    System.out.println("Thank You");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}