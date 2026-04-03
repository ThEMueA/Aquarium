package IOT.Aquarium.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;

import IOT.Aquarium.Services.ShellyServiceImp;

@Controller
public class HomeController {

	@Autowired
	private ShellyServiceImp Sh;
	
	@RequestMapping("/")
  public String index() {
		Sh.Update();
	  return "index.html";
  }
  
}
