package Com.shaninfotech.springframeWorkApp.beanScope;

import java.util.UUID;

public class UserTask {
	private String taskName;
	private final String taskId;

	public UserTask() {
		this.taskId = UUID.randomUUID().toString().substring(0, 8);
	}

	public String getTaskName() {
		return taskName;
	}

	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}

	public String getTaskId() {
		return taskId;
	}

	}
