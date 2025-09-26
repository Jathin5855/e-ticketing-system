package com.spring.ets.controller;

import java.security.Principal;
import java.util.Collection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.spring.ets.entity.Login;
import com.spring.ets.entity.LoginDTO;
import com.spring.ets.entity.RegistrationDTO;
import com.spring.ets.service.ETSService;

@Controller
public class LoginPageController {
	
	
	@Autowired 
	ETSService etsService; 
	
	
	public LoginPageController(ETSService etsService) {
		super();
		this.etsService = etsService;
	}

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	
	@GetMapping("/Registration")
	public String showRegistrationPage(Model model)
	{
		model.addAttribute("register",new RegistrationDTO());
		return "/Registration";
	}
	
	
	@PostMapping("/Register")
	public String registerUser(@ModelAttribute("register") RegistrationDTO newLogin,HttpSession session)
	{
	if(etsService.ifExistsByEmail(newLogin.getEmailID()))
	{
	session.setAttribute("message", "Email exists");
		return "/Registration";
	}
	System.out.println("Address Check");
		if(etsService.getAddressByHNo(newLogin.getAddress().gethNo(), newLogin.getAddress().getStreetName())!=null)
		{
			session.setAttribute("message", "Address exists");
			return "/Registration";
		}
		System.out.println("Address Check 2");
		
		
		newLogin.setPassword(passwordEncoder.encode(newLogin.getPassword()));
		if(newLogin.getOption() == 1) {
			newLogin.setRole("ROLE_ADMIN");
		}
		else if(newLogin.getOption() == 2)
			newLogin.setRole("ROLE_USER");
		
		etsService.saveRegistrationDetails(newLogin);
		session.setAttribute("message", "Registration sucessfull");
		return "redirect:/LoginPage";
	}
	
	@GetMapping("/")
	public String showLoginPage(Model model) {
		LoginDTO logindto = new LoginDTO();
		model.addAttribute("login",logindto);
		return "/LoginPage";
	}
	
	@GetMapping("/login-process")
	public String showLoginProcess(Principal p) {
		Login login =etsService.getLoginDetails(p.getName());
		if(login.getRole().equals("ROLE_ADMIN"))
			return "/AdminDashboard";
		else
			return "/Dashboard";
	}
	
	@GetMapping("/LoginPage")
	public String showingLoginPage(Model model) {
		LoginDTO logindto = new LoginDTO();
		model.addAttribute("login",logindto);
		return "/LoginPage";
	}
	
	@GetMapping("/Logout")
	public String displayLogout() {
		return "/Logout";
	}

}
