package Com.shaninfotech.springframeWorkApp.josDb;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

	private final EmployeeRepository employeeRepository;

	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@Transactional
	public void addEmployee(EmployeeEntity employee) {
		if (!employeeRepository.existsById(employee.getEmpId())) {
			employeeRepository.save(employee);
		}
	}

	@Transactional(readOnly = true)
	public EmployeeEntity getEmployee(int empId) {
		return employeeRepository.findById(empId);
	}

	@Transactional(readOnly = true)
	public List<EmployeeEntity> getAllEmployees() {
		return employeeRepository.findAll();
	}

	@Transactional(readOnly = true)
	public List<EmployeeEntity> getEmployeesOfDepartment(String department) {
		return employeeRepository.findByDepartment(department);
	}

	// business rule: raise salary by the given percentage
	@Transactional
	public void giveIncrement(int empId, double percentage) {

		EmployeeEntity employee = employeeRepository.findById(empId);

		if (employee != null) {
			double hike = employee.getSalary() * percentage / 100;
			employee.setSalary(employee.getSalary() + hike);
			employeeRepository.update(employee);
		}
	}

	@Transactional
	public void removeEmployee(int empId) {
		employeeRepository.deleteById(empId);
	}

	@Transactional(readOnly = true)
	public long countInDepartment(String department) {
		return employeeRepository.CountDepartment(department);
	}

	@Transactional(readOnly = true)
	public long totalEmployees() {
		return employeeRepository.count();
	}
}
