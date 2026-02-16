package a;

import java.util.Scanner;

import b.Employee;
import b.EmployeeDAO;

public class MyApp {

	public static void main(String[] args) {
       
		
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter ID : ");
		int id = sc.nextInt();
		System.out.print("Enter Name : ");
		String name = sc.next();
		System.out.print("Enter Email : ");
		String email = sc.next();
		System.out.print("Enter Salary : ");
		double salary = sc.nextDouble();
		Employee emp = new Employee(id,name,email,salary);
		
		
		EmployeeDAO edao = new EmployeeDAO();
		//edao.addEmployee(emp);
		
		edao.getAllEmployee().forEach((e)->{System.out.println(e.getId()+" "+e.getName()+" "+e.getEmail()+" "+e.getSalary());});
		
		//edao.updateEmployee(emp);
		
		
	}


}
