package Com.shaninfotech.springframeWorkApp.beanLifecycleScope;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class PaymentConfig {
	
	 @Bean
	    public AuditService auditService() {
	        return new AuditService();
	    }

	    @Bean(initMethod = "setupGateway", destroyMethod = "teardownGateway")
	    @Scope("singleton")
	    public PaymentGateWayService paymentGatewayService() {
	        return new PaymentGateWayService(auditService());
	    }

	    @Bean
	    @Scope("prototype")
	    public PaymentTransaction paymentTransaction() {
	        return new PaymentTransaction();
	    }

	    @Bean
	    public LifeCycleLoggingBeanPostProcessor lifecycleLoggingBeanPostProcessor() {
	        return new LifeCycleLoggingBeanPostProcessor();
	    }

}
