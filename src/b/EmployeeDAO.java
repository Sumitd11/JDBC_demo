package b;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
	//logic
	
	//insert 
	public void addEmployee(Employee emp) {
		
		String query = "INSERT INTO employee(name,email,salary) VALUES(?,?,?);";
		try{ 
			Connection con = DBConnection.createConnection();
		    PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, emp.getName());
			ps.setString(2, emp.getEmail());
			ps.setDouble(3, emp.getSalary());		
			ps.executeUpdate();
			System.out.println("Employee added successfully...!!!");
				} catch (SQLException e) {
					System.out.println("Something went wrong...????");
					e.printStackTrace();
				}
	}
	
	//view all employee
	public List <Employee> getAllEmployee(){
		List<Employee>list = new ArrayList<>();
		String query = "SELECT * FROM employee WHERE id = 2;";
		
		try {
			Connection con = DBConnection.createConnection();
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(query);
			
			while(rs.next()) {
				Employee emp = new Employee(rs.getInt("id"),
						                    rs.getString("name"),
						                    rs.getString("email"),
						                    rs.getDouble("salary"));
				list.add(emp);
			}
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		return list;
		
		
	}
	
	//update 
	public void updateEmployee(Employee emp) {

	    String query = "UPDATE employee SET name = ?, email = ?, salary = ? WHERE id = ?";

	    try {
	        Connection con = DBConnection.createConnection();
	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, emp.getName());
	        ps.setString(2, emp.getEmail());
	        ps.setDouble(3, emp.getSalary());
	        ps.setInt(4, emp.getId());   // employee ID

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Employee updated successfully...!!!");
	        } else {
	            System.out.println("Employee not found...!!!");
	        }

	    } catch (SQLException e) {
	        System.out.println("Something went wrong...????");
	        e.printStackTrace();
	    }
	}

	
	//delete 
	public void deleteEmployee(int id) {

	    String query = "DELETE FROM employee WHERE id = ?";

	    try {
	        Connection con = DBConnection.createConnection();
	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, id);

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Employee deleted successfully...!!!");
	        } else {
	            System.out.println("Employee not found...!!!");
	        }

	    } catch (SQLException e) {
	        System.out.println("Something went wrong...????");
	        e.printStackTrace();
	    }
	}


}
