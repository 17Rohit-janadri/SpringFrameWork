package Com.shaninfotech.springframeWorkApp.beanLifecycleScope;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

public class PaymentGateWayService implements BeanNameAware, ApplicationContextAware, InitializingBean, DisposableBean {

	private final AuditService auditService;
	private String beanName;
	private boolean connected;

	// 1. Constructor - dependency injected through the constructor
	public PaymentGateWayService(AuditService auditService) {
		this.auditService = auditService;
		System.out.println("1. Constructor : PaymentGatewayService instance created");
	}

	// 2. BeanNameAware
	@Override
	public void setBeanName(String name) {
		this.beanName = name;
		System.out.println("2. setBeanName : container assigned bean name \"" + name + "\"");
	}

	// 3. ApplicationContextAware
	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		System.out.println("3. setApplicationContext : container reference injected");
	}

	// 4. @PostConstruct
	@PostConstruct
	public void init() {
		System.out.println("4. @PostConstruct : annotation-based initialization");
	}

	// 5. InitializingBean
	@Override
	public void afterPropertiesSet() {
		System.out.println("5. afterPropertiesSet : InitializingBean callback");
	}

	// 6.Custom init-Method(declared in PaymentConfig)
	public void setupGateway() {
		this.connected = true;
		System.out.println("6. setupGateway : Custom init-Method,gateWay is now CONNECTED ");
	}

	// --- Business method: bean is fully initialized and ready here ----
	public void processPayment(PaymentTransaction transaction) {
		if (!connected) {
			throw new IllegalStateException("Gateway not initialised");

		}
		transaction.markCompleted();
		auditService.record("Processed" + transaction.getTransactionId() + "of Rs." + transaction.getAmount() + "for"
				+ transaction.getCustomer().getName());
		System.out.println(">>" + transaction);
	}

	// 7. @preDestroy
	@PreDestroy
	public void cleanup() {
		System.out.println("7. @PreDestroy : annotation-based cleanup");
	}

//8. DisposibleBean
	public void destroy() {
		System.out.println("8. destroy :DisposableBean callback");
	}

// 9. Custom destroy-method(declared in PaymentConfig)
	public void teardownGateway() {
		this.connected = false;
		System.out.println("9. teardownGateway :custom destroy-method,gateway DISCONNECTED");
	}

}
