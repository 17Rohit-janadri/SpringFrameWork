package Com.shaninfotech.springframeWorkApp.beanScope;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class ScopeConfig {
	
	@Bean
	@Scope("singleton")
	public GlobalConfig globalConfig() {
		GlobalConfig config=new GlobalConfig();
		config.setAppName("SpringDemoApp");
		return config;
	}
	
	@Bean
	@Scope("prototype")
	public UserTask userTask() {
		return new UserTask();
		
	}
	

}
