package Com.shaninfotech.springframeWorkApp.springEx;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import Com.shaninfotech.springframeWorkApp.Car;
import Com.shaninfotech.springframeWorkApp.Engine;

@Configuration
@ComponentScan(basePackages = "Com.shaninfotech.springframeWorkApp")
public class AppConfig {
	@Bean
	public Engine engine() {
		return new Engine();
		
	}
	@Bean
	public Car car() {
		return new Car(engine());
		
	}

}
