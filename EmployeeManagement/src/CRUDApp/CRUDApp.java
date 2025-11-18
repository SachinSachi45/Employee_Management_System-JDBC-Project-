package CRUDApp;

import java.util.Scanner;

import EmployeeClass.Employee;
import EmployeeService.EmployeeService;

public class CRUDApp {

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		EmployeeService service = new EmployeeService();
		
		while(true) {
			System.out.println("----Employee CRUD Application-----");
			System.out.println("1. Add New Employee");
			System.out.println("2. View Employee by Id");
			System.out.println("3. View All Employee");
			System.out.println("4. Update Employee");
			System.out.println("5. Delete Employee");
			System.out.println("6. Exit");
			System.out.println("Enter choice: ");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("Enter ID: ");
				int id = sc.nextInt();
				System.out.println("Enter name: ");
				String name = sc.next();
				System.out.println("Enter salary: ");
				double salary = sc.nextDouble();
				service.addEmployee(new Employee(id,name,salary));
				break;
			
			case 2:
				System.out.println("Enter ID: ");
				service.viewEmployee(sc.nextInt());
				break;
				
			case 3 :
				service.viewAllEmployee();
				break;
				
			case 4:
				System.out.println("Enter ID to update: ");
				int uid = sc.nextInt();
				System.out.println("Enter new name: ");
				String newName= sc.next();
				System.out.println("Enter new Salary: ");
				Double newSalary=sc.nextDouble();
				service.updateEmployee(new Employee(uid,newName,newSalary));
				break;
				
			case 5:
				System.out.println("Enter ID to delete: ");
				service.deleteEmployee(sc.nextInt());
				break;
				
			case 6:
				System.out.println("Existion...");
				System.exit(0);
				break;
				
				default:
					System.out.println("Invalid choice!");
				
			}
	}
	}
}
