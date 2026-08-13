package Com.shaninfotech.springframeWorkApp.newApp;

import org.springframework.stereotype.Component;

@Component
public class Vehicle {
	
	private int veh_regNo;
	private String  vehName;
	
	public Vehicle() {	
	}

	public int getVeh_regNo() {
		return veh_regNo;
	}

	public void setVeh_regNo(int veh_regNo) {
		this.veh_regNo = veh_regNo;
	}

	public String getVehName() {
		return vehName;
	}

	public void setVehName(String vehName) {
		this.vehName = vehName;
	}

	@Override
	public String toString() {
		return "Vehicle [veh_regNo=" + veh_regNo + ", vehName=" + vehName + "]";
	}
	
	
	

}
