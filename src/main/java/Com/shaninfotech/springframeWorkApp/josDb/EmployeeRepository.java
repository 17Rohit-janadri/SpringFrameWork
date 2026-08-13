package Com.shaninfotech.springframeWorkApp.josDb;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {

	private final SessionFactory sessionFactory;

	public EmployeeRepository(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	private Session session() {
		return sessionFactory.getCurrentSession();
	}

	// CREATE
	public void save(EmployeeEntity employee) {
		session().save(employee);
	}

	// READ one
	public EmployeeEntity findById(int empId) {
		return session().get(EmployeeEntity.class, empId);
	}

	// READ all
	public List<EmployeeEntity> findAll() {
		return session().createQuery("FROM EmployeeEntity ORDER BY empId", EmployeeEntity.class).getResultList();
	}

	// READ by department
	public List<EmployeeEntity> findByDepartment(String department) {
		return session()
				.createQuery("FROM EmployeeEntity WHERE department = :dept ORDER BY empId", EmployeeEntity.class)
				.setParameter("dept", department).getResultList();
	}
	// Update
	public void update(EmployeeEntity employee) {
		session().update(employee);
		
	}
	

	// Delete
	public void deleteById(int empId) {
		EmployeeEntity employee = session().get(EmployeeEntity.class, empId);
		if (employee != null) {
			session().delete(employee);
		}
	}

	// COUNT BY DEPARTMENT
	public long CountDepartment(String department) {
		return session().createQuery("select count(e) from EmployeeEntity e where e.department = :dept", Long.class)
				.setParameter("dept", department).getSingleResult();

	}

	// COUNT ALL
	public long count() {
		return session().createQuery("select count(e) from EmployeeEntity e", Long.class).getSingleResult();

	}

	public boolean existsById(int empId) {
		return session().get(EmployeeEntity.class, empId) != null;

	}
}
