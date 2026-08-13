package Com.shaninfotech.springframeWorkApp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import Com.shaninfotech.springframeWorkApp.injectionStyles.NotificationService;

import Com.shaninfotech.springframeWorkApp.springEx.AppConfig;

public class App {
	public static void main(String[] args) {
		System.out.println("Hello World!");
//        Engine e=new Engine();
//        Car car=new Car(e);
//        car.drive(); // tightly coupled to Concrete classes
//		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//		Car car = context.getBean(Car.class);
//		car.drive();
//
//		ApplicationContext context1 = new AnnotationConfigApplicationContext(AppConfig.class);
//		Book book = context.getBean(Book.class);
//		book.bookDetails();
//
//		ApplicationContext context2 = new AnnotationConfigApplicationContext(AppConfig.class);
//		Vehicle v = context2.getBean(Vehicle.class);
//		v.setVeh_regNo(7965);
//		v.setVehName("benz");
//		System.out.println(v.getVehName() + ":" + v.getVeh_regNo());
		
		ApplicationContext context3 = new AnnotationConfigApplicationContext(AppConfig.class);
		NotificationService s=context3.getBean(NotificationService.class);
		System.out.println("------ Constructor Based Injection--------");
		s.notifyMessage();
		System.out.println("----------Setter Based Injection");
		s.notifyUser();
	}
}
