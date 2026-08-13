package Com.shaninfotech.springframeWorkApp;

import java.math.BigDecimal;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import Com.shaninfotech.springframeWorkApp.springDbApp.CustomerEntity;
import Com.shaninfotech.springframeWorkApp.springDbApp.CustomerService;
import Com.shaninfotech.springframeWorkApp.springDbApp.PaymentEntity;
import Com.shaninfotech.springframeWorkApp.springDbApp.PaymentJpaConfig;
import Com.shaninfotech.springframeWorkApp.springDbApp.PaymentService;

public class CustPaymentMainApp {

	public static void main(String[] args) {

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(PaymentJpaConfig.class);

		CustomerService customerService = context.getBean(CustomerService.class);
		PaymentService paymentService = context.getBean(PaymentService.class);

		CustomerEntity rajesh = new CustomerEntity("CUST01", "Rajesh Kumar", "Bengaluru", "SB100234");

		CustomerEntity priya = new CustomerEntity("CUST02", "Priya Sharma", "Pune", "SB100987");

		// CREATE - register customers
		customerService.registerCustomer(rajesh);
		customerService.registerCustomer(priya);

		// CREATE - process payments
		paymentService.processPayment("TXN1001", rajesh, new BigDecimal("15000.00"));
		paymentService.processPayment("TXN1002", priya, new BigDecimal("42500.50"));
		paymentService.processPayment("TXN1003", rajesh, new BigDecimal("2300.00"));

		// READ - all payments
		for (PaymentEntity txn : paymentService.getAllPayments()) {
			System.out.println(txn);
		}

		// READ - payments by one customer
		for (PaymentEntity txn : paymentService.getPaymentsByCustomer("CUST01")) {
			System.out.println(" " + txn);
		}
		// update - customer and transaction
		System.out.println("\n===== updating ======");
		rajesh.setCity("Mysore");
		customerService.updateCustomer(rajesh);
		paymentService.updateStatus("TXN1002","REFUNDED");
		
		//read all customer
		System.out.println("\n=====all Customer======");
		customerService.getAllCustomers().forEach(c->System.out.println(" "+c));
		
		//Delete - a payment
		System.out.println("\n===== Deleting TXN1003======");
		paymentService.deletePayment("TXN1003");
		
		
		//count
		System.out.println("\n====Summary=====");
		System.out.println("Total payments :"+paymentService.totalPayments());
		System.out.println("total customers:"+customerService.getAllCustomers().size());
		
		context.close();
		

	}

}
