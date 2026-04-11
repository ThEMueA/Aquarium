package IOT.Aquarium.Dto;

public class ShellyData {
	private float temp;
	private String status;
	public ShellyData() {
		
	}
	public float getTemp() {
		return temp;
	}
	public void setTemp(float temp) {
		this.temp = temp;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public ShellyData(float temp, String status) {
		super();
		this.temp = temp;
		this.status = status;
	}
	
	
	
}
