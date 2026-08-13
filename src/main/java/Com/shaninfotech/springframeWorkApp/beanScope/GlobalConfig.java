package Com.shaninfotech.springframeWorkApp.beanScope;

import java.util.UUID;

public class GlobalConfig {
	private String appName;
	private final String instanceId;

	public GlobalConfig() {
		this.instanceId = UUID.randomUUID().toString().substring(0, 8);
	}

	public String getAppName() {
		return appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}

	public String getInstanceId() {
		return instanceId;
	}

}
