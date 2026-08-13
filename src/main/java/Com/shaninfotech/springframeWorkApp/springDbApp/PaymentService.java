package Com.shaninfotech.springframeWorkApp.springDbApp;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

	private final PayementRepository paymentRepository;
	private final CustomerService customerService;

	public PaymentService(PayementRepository paymentRepository, CustomerService customerService) {
		this.paymentRepository = paymentRepository;
		this.customerService = customerService;
	}

	// CREATE - ensure customer exists, then save the transaction (one unit)
	@Transactional
	public PaymentEntity processPayment(String txnId, CustomerEntity customer, BigDecimal amount) {
		if (!customerService.exist(customer.getCustomerid())) {
			customerService.registerCustomer(customer);
		}
		PaymentEntity txn = new PaymentEntity(txnId, customer, amount);
		txn.markCompleted();
		paymentRepository.save(txn);
		return txn;
	}

	// READ one
	@Transactional(readOnly = true)
	public PaymentEntity getPayment(String txnId) {
		return paymentRepository.findById(txnId);
	}

	// READ all
	@Transactional(readOnly = true)
	public List<PaymentEntity> getAllPayments() {
		return paymentRepository.findAll();
	}

	// READ by Customer
	@Transactional(readOnly = true)
	public List<PaymentEntity> getPaymentsByCustomer(String customerId) {
		return paymentRepository.findByCustomerId(customerId);
	}

	// UPDATE
	@Transactional
	public void updateStatus(String txnId, String status) {
		paymentRepository.deleteById(txnId);
	}
	
	@Transactional
	public void deletePayment(String txnId) {
		paymentRepository.deleteById(txnId);
	}

	// count
	@Transactional(readOnly = true)
	public long totalPayments() {
		return paymentRepository.count();

	}
	
	

}
