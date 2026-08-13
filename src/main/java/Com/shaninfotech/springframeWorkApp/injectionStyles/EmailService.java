package Com.shaninfotech.springframeWorkApp.injectionStyles;

import org.springframework.stereotype.Component;

@Component
public class EmailService  implements MessageService{

	@Override
	public void sendMessage() {
		System.out.println("hey Rohit, tomorrow u need be At 9:30am to the class");
		System.out.println("Thanks and Rejects \n CEO \n Shanmukh v inamdar ");
		
	}

}
