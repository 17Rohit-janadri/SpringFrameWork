package Com.shaninfotech.springframeWorkApp;

public class Car {
	private Engine engine;
	
	public Car(Engine e) {
		//engine=new Engine();
		this.engine=e;
		
		
	}
	
	public void drive() {
		engine.Start();
		System.out.println("Started Driving");
	}

}
