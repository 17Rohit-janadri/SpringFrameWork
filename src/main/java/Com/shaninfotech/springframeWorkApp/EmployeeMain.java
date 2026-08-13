package Com.shaninfotech.springframeWorkApp;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import Com.shaninfotech.springframeWorkApp.josDb.EmployeeAppConfig;
import Com.shaninfotech.springframeWorkApp.josDb.EmployeeEntity;
import Com.shaninfotech.springframeWorkApp.josDb.EmployeeService;

public class EmployeeMain {

	public static void main(String[] args) {

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(EmployeeAppConfig.class);

		EmployeeService employeeService = context.getBean(EmployeeService.class);

		// CREATE
		System.out.println("\n===== Adding employees =====");
		employeeService.addEmployee(new EmployeeEntity(101, "Kiran Kulkarni", "Development", 65000.0));

		employeeService.addEmployee(new EmployeeEntity(102, "Meera Joshi", "Testing", 52000.0));

		employeeService.addEmployee(new EmployeeEntity(103, "Arjun Nair", "Development", 78000.0));

		// READ all
		System.out.println("\n===== All employees =====");
		List<EmployeeEntity> allEmployees = employeeService.getAllEmployees();

		for (EmployeeEntity employee : allEmployees) {
			System.out.println(" " + employee);
		}

		// READ by department
		System.out.println("\n===== Development department =====");

		List<EmployeeEntity> devTeam = employeeService.getEmployeesOfDepartment("Development");

		for (EmployeeEntity employee : devTeam) {
			System.out.println(" " + employee);
		}

		// READ one
		System.out.println("\n======Fetch employee 102=====");
		System.out.println(" " + employeeService.getEmployee(102));

		// Update
		System.out.println("\n=====10% increment for employee 102=====");
		employeeService.giveIncrement(102, 10);
		System.out.println(" " + employeeService.getEmployee(102));

		// Delete
		System.out.println("\n====== Removing employee 103=====");
		employeeService.removeEmployee(103);

		// Count
		System.out.println("\n=====Summary======");
		System.out.println(" Total employees:" + employeeService.totalEmployees());
		System.out.println("In Development:" + employeeService.countInDepartment("Development"));

		context.close();
	}

}
