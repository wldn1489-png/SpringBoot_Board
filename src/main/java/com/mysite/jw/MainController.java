package com.mysite.jw;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
public class MainController {
	@GetMapping("/jw")
	@ResponseBody
	public String index() {
		return "jw가 맞습니다";
		
		
	}
	@GetMapping("/")
	public String root() {
		return "redirect:/question/list";
	}
}
