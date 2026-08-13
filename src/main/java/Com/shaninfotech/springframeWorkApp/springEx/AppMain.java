package Com.shaninfotech.springframeWorkApp.springEx;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import Com.shaninfotech.springframeWorkApp.Car;

public class AppMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		Car car=context.getBean(Car.class);
		car.drive();
		
		

	}

}
