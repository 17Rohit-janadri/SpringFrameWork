package Com.shaninfotech.springframeWorkApp.beanLifecycleScope;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

public class LifeCycleLoggingBeanPostProcessor implements BeanPostProcessor {

	@Override
	public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {

		if (bean instanceof PaymentGateWayService) {
			System.out.println("[BeanPostProcessor] before initialization of '" + beanName + "'");
		}

		return bean;
	}

	@Override
	public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {

		if (bean instanceof PaymentGateWayService) {
			System.out.println("[BeanPostProcessor] after initialization of '" + beanName + "'");
		}

		return bean;
	}
}
