package Com.shaninfotech.springframeWorkApp;

import java.math.BigDecimal;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import Com.shaninfotech.springframeWorkApp.beanLifecycleScope.Customer;
import Com.shaninfotech.springframeWorkApp.beanLifecycleScope.PaymentConfig;
import Com.shaninfotech.springframeWorkApp.beanLifecycleScope.PaymentGateWayService;
import Com.shaninfotech.springframeWorkApp.beanLifecycleScope.PaymentTransaction;


public class ScopeMainApp {

	public static void main(String[] args) {

		System.out.println("==== Starting spring container=====");
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(PaymentConfig.class);

		System.out.println("\n===== SINGLETON scope: same instance every time =====");

		PaymentGateWayService gateway1 = context.getBean(PaymentGateWayService.class);
		PaymentGateWayService gateway2 = context.getBean(PaymentGateWayService.class);

		System.out.println("gateway1 hashCode : " + System.identityHashCode(gateway1));
		System.out.println("gateway2 hashCode : " + System.identityHashCode(gateway2));
		System.out.println("Same instance? : " + (gateway1 == gateway2));

		System.out.println("\n===== PROTOTYPE scope: a new instance every time =====");

		PaymentTransaction txn1 = context.getBean(PaymentTransaction.class);
		PaymentTransaction txn2 = context.getBean(PaymentTransaction.class);

		System.out.println("txn1 hashCode : " + System.identityHashCode(txn1));
		System.out.println("txn2 hashCode : " + System.identityHashCode(txn2));
		System.out.println("Same instance? : " + (txn1 == txn2));

		System.out.println("\n===== Processing payments through the singleton gateway =====");

		Customer rajesh = new Customer("CUST01", "Rajesh Kumar", "Bengaluru", "SBI00234");

		Customer priya = new Customer("CUST02", "Priya Sharma", "Pune", "SBI00987");

		txn1.setCustomer(rajesh);
		txn1.setAmount(new BigDecimal("15000.00"));
		gateway1.processPayment(txn1);

		txn2.setCustomer(priya);
		txn2.setAmount(new BigDecimal("42500.50"));
		gateway2.processPayment(txn2);
		
		System.out.println("\n==== Closing Spring Container=====");
		context.close();
		System.out.println("\nNote: the prototype @PreDestroy was called by the container.");
	}
}
