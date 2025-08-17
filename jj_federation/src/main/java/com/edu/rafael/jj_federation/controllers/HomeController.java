package com.edu.rafael.jj_federation.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

	@RequestMapping(value = "/home")
	@ResponseBody // This annotation tells Spring to return the String directly as the response body
	public String displayHomePage() {
		return "FEDERAÇÃO DE JIU-JITSU";
	}
}
