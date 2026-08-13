package Com.shaninfotech.springframeWorkApp.springDbApp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

@Repository
public class CustomerRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	//Create
	public void save(CustomerEntity customer) {
        entityManager.persist(customer);
    }
	
	
	
	//Read one
	public CustomerEntity findById(String customerId) {
        return entityManager.find(CustomerEntity.class, customerId);
    }
	
	//Read all
	 public List<CustomerEntity> findAll() {
	        return entityManager.createQuery(
	                "SELECT c FROM CustomerEntity c ORDER BY c.customerid",
	                CustomerEntity.class)
	                .getResultList();
	    }
	 
	 //update
	 public void update(CustomerEntity customer) {
	        entityManager.merge(customer);
	    }
	 
	 //Delete
	 public void delete(String customerId) {
	        CustomerEntity customer = entityManager.find(CustomerEntity.class, customerId);
	        if (customer != null) {
	            entityManager.remove(customer);
	        }
	    }
	 // Helper: dose this customer already exist?
	 public boolean existsById(String customerId) {
		return entityManager.find(CustomerEntity.class,customerId)!=null;
		 
	 }


}
