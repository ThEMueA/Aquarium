package IOT.Aquarium.Services;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;




@Service
@EnableAsync
public class ShellyServiceImp {

	 float temp;
	 String status;
	 private final String updateUri ="http://172.16.172.144/rpc/Shelly.GetStatus";
	 private final String switchUri ="http://172.16.172.144/rpc/Switch.Toggle?id=0";
	 //
	 HttpClient client = HttpClient.newHttpClient();
	 
	 
	 Logger logger = LoggerFactory.getLogger(ShellyServiceImp.class);
	 

	
	
	
	public float getTemp() {
		return temp;
	}




	 public void setTemp(float temp) {
		 temp = temp;
	 }




	 public String getStatus() {
		 return status;
	 }




	 public void setStatus(String status) {
		 status = status;
	 }




	 
	 
	public ShellyServiceImp() {
	}




	@Scheduled(fixedRate = 900)
	public void Update() {
		
		
			HttpRequest updateRequest = HttpRequest.newBuilder()
						.GET()
						.header("oke", updateUri)
						.uri(URI.create(updateUri))
						.build();
			
			
			HttpRequest switchRequest = HttpRequest.newBuilder()
					.GET()
					.header("oke", switchUri)
					.uri(URI.create(switchUri))
					.build();
				
			
		
		
		try {
		 HttpResponse<String> response = client.send(updateRequest, HttpResponse.BodyHandlers.ofString());
		 status = response.body();
		 
			
			 int index = status.indexOf("temperature:100"); //index 1306 
			 index+=33; 
			 status = status.substring(index, index+ 4);
			  
			 
			  temp = Float.parseFloat(status);
			  
			  status = response.body();
			 		 
		 
		  index = status.indexOf("switch:0");
		 status = status.substring(index, index+ 64);
		 index = status.indexOf("output");
		 status = status.substring(index+8, index+ 13);
	     status = status.replace(",", "");

		 
		}
		
		
		
		
		catch(Exception e) {  	logger.info(e.toString());}
	
		
		
		 logger.info(temp+""); 
		 logger.info(status); 
		 
		 if(temp>26&&Boolean.parseBoolean(status))
		 {
		  try { HttpResponse<String> response = client.send(switchRequest,
		  HttpResponse.BodyHandlers.ofString());  }
		  
		  catch(Exception e) { logger.info(e.toString());}
		 
		 }
		 
		 
		 
		 if(temp<25&&!Boolean.parseBoolean(status)) {
			 
			 try { HttpResponse<String> response = client.send(switchRequest,
					  HttpResponse.BodyHandlers.ofString()); }
					  
					  catch(Exception e) { logger.info(e.toString());}
			 
		 }
		
		
		
	}
}
