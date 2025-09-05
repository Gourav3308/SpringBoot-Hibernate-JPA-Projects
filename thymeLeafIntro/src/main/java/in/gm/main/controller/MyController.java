package in.gm.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
public class MyController {

	@PostMapping("/regform")
	public String openPage(@RequestParam("name1") String myname, Model model) {
		
		model.addAttribute("model_name", myname);
		return "profile";
	}
}
