package Com.shaninfotech.springframeWorkApp.springDbApp;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {
	
	private final CustomerRepository customerRepository;
	
	public CustomerService(CustomerRepository customerRepository) {
	    this.customerRepository = customerRepository;
	}
	// CREATE
    @Transactional
    public void registerCustomer(CustomerEntity customer) {
        if (!customerRepository.existsById(customer.getCustomerid())) {
            customerRepository.save(customer);
        }
    }

    // READ one
    @Transactional(readOnly = true)
    public CustomerEntity getCustomer(String customerId) {
        return customerRepository.findById(customerId);
    }

    // READ all
    @Transactional(readOnly = true)
    public List<CustomerEntity> getAllCustomers() {
        return customerRepository.findAll();
    }
    
    // UPDATE
    @Transactional
    public void updateCustomer(CustomerEntity customer) {
            customerRepository.update(customer);
        }
    

    // DELETE
    @Transactional
    public void removeCustomer(String customerId) {
            customerRepository.delete(customerId);
        }
    @Transactional(readOnly = true)
    public boolean exist(String customerId) {
		return customerRepository.existsById(customerId);
    	
    }
    
    }


