import java.sql.*;
import java.util.*;
class EmployeeManagement {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String args[]) {

        String url = "jdbc:mysql://localhost:3306/company";
        String user = "root";              // mysql username
        String pass = "Omkar82005$";     // mysql password

        Scanner sc = new Scanner(System.in);

        try {
            // load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // connect to database
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("Connected Successfully to Database!");

            OUTER:
            while (true) {
                System.out.println("\n--- Employee Management System ---");
                System.out.println("1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int ch = sc.nextInt();
                switch (ch) {
                    case 1 ->                         {
                            // insert record
                            System.out.print("Enter ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter Name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter Department: ");
                            String dept = sc.nextLine();
                            System.out.print("Enter Salary: ");
                            double sal = sc.nextDouble();
                            String q = "insert into employee values(?,?,?,?)";
                        try (PreparedStatement ps = con.prepareStatement(q)) {
                            ps.setInt(1, id);
                            ps.setString(2, name);
                            ps.setString(3, dept);
                            ps.setDouble(4, sal);
                            int i = ps.executeUpdate();
                            if (i > 0)
                                System.out.println("Employee added successfully!");
                            else
                                System.out.println("Error inserting record!");
                        }
                        }

                    case 2 ->                         {
                            // view records
                            String q = "select * from employee";
                        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(q)) {
                            System.out.println("\nID\tName\t\tDepartment\tSalary");
                            System.out.println("---------------------------------------------");
                            while (rs.next()) {
                                System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t\t" +
                                        rs.getString(3) + "\t" + rs.getDouble(4));
                            }                              }
                        }

                    case 3 ->                         {
                            // update record
                            System.out.print("Enter ID to update: ");
                            int id = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter new Name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter new Department: ");
                            String dept = sc.nextLine();
                            System.out.print("Enter new Salary: ");
                            double sal = sc.nextDouble();
                            String q = "update employee set name=?, department=?, salary=? where id=?";
                        try (PreparedStatement ps = con.prepareStatement(q)) {
                            ps.setString(1, name);
                            ps.setString(2, dept);
                            ps.setDouble(3, sal);
                            ps.setInt(4, id);
                            int i = ps.executeUpdate();
                            if (i > 0)
                                System.out.println("Employee details updated!");
                            else
                                System.out.println("No record found for given ID!");
                        }
                        }

                    case 4 ->                         {
                            // delete record
                            System.out.print("Enter ID to delete: ");
                            int id = sc.nextInt();
                            String q = "delete from employee where id=?";
                            PreparedStatement ps = con.prepareStatement(q);
                            ps.setInt(1, id);
                            int i = ps.executeUpdate();
                            if (i > 0)
                                System.out.println("Employee deleted successfully!");
                            else
                                System.out.println("No record found with that ID!");
                            ps.close();
                        }
                    case 5 -> {
                        System.out.println("Exiting... Thank you!");
                        con.close();
                        sc.close();
                        break OUTER;
                    }
                    default -> System.out.println("Invalid choice, please try again!");
                }
            }

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println(e);
        }
    }
}