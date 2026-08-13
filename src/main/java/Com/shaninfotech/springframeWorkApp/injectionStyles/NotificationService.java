package Com.shaninfotech.springframeWorkApp.injectionStyles;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class NotificationService {
	
	private EmailService emailService ;
	private MessageService messageService;
	
	@Autowired // Instead of you Manually creating object using the new keyword,
	// for this variable and pass it to me automatically.
	public NotificationService(EmailService emailService) {
		this.emailService=emailService;
	}
	
	public void notifyMessage() {
		emailService.sendMessage();
		
	}
	
	@Autowired
	public void setMessage(MessageService messageService) {
		this.messageService=messageService;
	}
	
	public void notifyUser() {
		if(messageService !=null) {
			messageService.sendMessage();
		}
	}
		
	

}
