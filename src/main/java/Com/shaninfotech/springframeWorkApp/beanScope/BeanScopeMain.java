package Com.shaninfotech.springframeWorkApp.beanScope;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BeanScopeMain {
	public static void main(String[] args) {

		// Initialize Spring IoC Container
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ScopeConfig.class);

		System.out.println("\n----- SINGLETON SCOPE DEMO -----");
		GlobalConfig config1 = context.getBean(GlobalConfig.class);
		GlobalConfig config2 = context.getBean(GlobalConfig.class);

		System.out.println("Config1 Instance ID: " + config1.getInstanceId());
		
		System.out.println("Config2 Instance ID: " + config2.getInstanceId());
		
		System.out.println("Are both Config instances identical? " + (config1 == config2));
		

		System.out.println("\n----- PROTOTYPE SCOPE DEMO -----");
		UserTask task1 = context.getBean(UserTask.class);
		task1.setTaskName("Generate Report");

		UserTask task2 = context.getBean(UserTask.class);
		task2.setTaskName("Send Email");

		System.out.println("Task1 ID [" + task1.getTaskName() + "] : " + task1.getTaskId());

		System.out.println("Task2 ID [" + task2.getTaskName() + "] : " + task2.getTaskId());

		System.out.println("Are both Task instances identical? " + (task1 == task2));

		context.close();
	}
}
