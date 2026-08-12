package com.app.controller;

import com.app.SpringbootDay1Application;
import com.app.model.Student;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
private final SpringbootDay1Application springbootDay1Application;
	HomeController(SpringbootDay1Application springbootDay1Application) {
		this.springbootDay1Application = springbootDay1Application;
	}
@RequestMapping	("/")
public String login()
{
	return "login";
}
@RequestMapping("/register")
public String register()
{
	return"register";
}
@RequestMapping("/log")
public String studentlogin(@RequestParam("username")String un,@RequestParam("password")String p,Model m)
{
	//System.out.println(un+" "+p);
	m.addAttribute("un", un); // backend to ui
	m.addAttribute("p", p); // b 2 u
 return "success";	
}
@RequestMapping("/reg")
public String studentregister(@ModelAttribute Student s, Model m) //all get
{
	System.out.println(s.getRollno());
	System.out.println(s.getName());
	System.out.println(s.getAge());
	System.out.println(s.getUsername());
	System.out.println(s.getPassword());
	m.addAttribute("s", s); // backend to ui
	
	return"success";
}
}
