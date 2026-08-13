package Com.shaninfotech.springframeWorkApp.beanLifecycleScope;

public class AuditService {
	
	public void record(String message) {
		System.out.println("[Audit]"+message);
		
	}

}
