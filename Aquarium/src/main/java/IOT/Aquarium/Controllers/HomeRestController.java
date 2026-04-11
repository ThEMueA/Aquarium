package IOT.Aquarium.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;

import IOT.Aquarium.Dto.ShellyData;
import IOT.Aquarium.Services.ShellyServiceImp;

@RestController
public class HomeRestController {

	@Autowired
	private ShellyServiceImp shellyImp;
	
	
	@RequestMapping("/update")
	  public ShellyData update() {
			
		  return new ShellyData(shellyImp.getTemp(),shellyImp.getStatus());
	  }
  
}
