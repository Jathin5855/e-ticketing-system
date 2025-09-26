package com.spring.ets.controller;

import java.security.Principal;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.spring.ets.entity.AddBusDTO;
import com.spring.ets.entity.BusDetails;
import com.spring.ets.entity.Login;
import com.spring.ets.entity.ReconfigureDTO;
import com.spring.ets.entity.BusService;
import com.spring.ets.service.ETSService;

@Controller
public class AdminDashboardController {
	
	@Autowired 
	ETSService etsService; 
	
	public AdminDashboardController(ETSService etsService) {
		super();
		this.etsService = etsService;
	}

	@GetMapping("/AdminDashboard")
	public String showLoginPage(Model model,Principal p) {
		String username = p.getName();
		Login login = etsService.getLoginDetails(username);
		model.addAttribute("login",login);
		model.addAttribute("bookings",etsService.getDetailedBookingsForAdmin(etsService.getAdminId(login.getId())));
		return "/AdminDashboard";
	}
	
	@GetMapping("/AddBus")
	public String addBus(Model model,Principal p)
	{
		String username = p.getName();
		Login login = etsService.getLoginDetails(username);
		model.addAttribute("login",login);
		model.addAttribute("newBus",new AddBusDTO());
		return "/AddBus";
	}
	
	@PostMapping("/AddBus")
	public String addBusToDB(@ModelAttribute("newBus") AddBusDTO newBus ,Principal p,Model model,HttpSession session)
	{
		String username = p.getName();
		Login login = etsService.getLoginDetails(username);
		model.addAttribute("login",login);
		
		Long admin_id = etsService.getAdminId(login.getId());
		System.out.println(newBus.getName());
		
		String s = "Sleeper";
		String ac = "AC";
		
		if(newBus.getAC()==2)
			ac = "Non-AC";
			
		if(newBus.getSleeper()==2)
			s = "Semi-Sleeper";
		else if(newBus.getSleeper()==3)
			s = "Seater";
		
		String[] stops = newBus.getRoute().split("-");
		newBus.setTypeName(s+"-"+ac+"-"+newBus.getCapacity());
		Long end_id=null,start_id = null; 
		
		Long[] stop_id = new Long[stops.length];
		
		for(int i=0;i<stops.length;i++)
		{
			String stop_name = newBus.getName()+" @ "+stops[i];
			System.out.println(stop_name);
			etsService.saveStop(stop_name,i+1,admin_id);
			stop_id[i] = etsService.getStopIdByName(stop_name);
			if(i==0)
				start_id = etsService.getStopIdByName(stop_name);
			else if(i==stops.length-1)
				end_id = etsService.getStopIdByName(stop_name);
		}
		
		String[] milesInfo= newBus.getMilesInfo().split("-"); 
		
		int miles = 0;
		if((milesInfo.length-1)> stop_id.length)
		{
			session.setAttribute("message","Invalid route");
		}
		for(int i=0;i<milesInfo.length;i++)
		{
			miles+=Integer.parseInt(milesInfo[i]);
			etsService.saveMiles(stop_id[i],stop_id[i+1],Integer.parseInt(milesInfo[i]));
		}
		newBus.setTotalMiles(miles);
		
		System.out.println("End stop : "+end_id+" Start stop : "+start_id);
		etsService.saveRoute(newBus, end_id, start_id);
		Long route_id = etsService.getRouteIdByName(newBus.getRoute());
		
		System.out.println("Route Id" + route_id);
		
		etsService.saveBus(ac,s,newBus,route_id,admin_id);
		
		session.setAttribute("message", "Bus added successfully");
		return "/AdminDashboard";
	}
	
	@GetMapping("/AddService")
	public String addService(Model model,Principal p)
	{
		String username = p.getName();
		Login login = etsService.getLoginDetails(username);
		model.addAttribute("login",login);
		model.addAttribute("addService",new BusService());
		return "/AddService";
	}
	@GetMapping("/AddServiceType")
	public String addServiceType(Model model,Principal p)
	{
		String username = p.getName();
		Login login = etsService.getLoginDetails(username);
		model.addAttribute("services",etsService.getAllBusesAdmin(etsService.getAdminId(login.getId())));
		
		model.addAttribute("login",login);
		model.addAttribute("newBus",new AddBusDTO());
		return "/AddServiceType";
	}
	
	@PostMapping("/AddServiceType")
	public String saveServiceType(@ModelAttribute("newBus") AddBusDTO newBus,Principal p)
	{
		String s = "Sleeper";
		String ac = "AC";
		
		if(newBus.getAC()==2)
			ac = "Non-AC";
			
		if(newBus.getSleeper()==2)
			s = "Semi-Sleeper";
		else if(newBus.getSleeper()==3)
			s = "Seater";
		
		newBus.setTypeName(s+"-"+ac+"-"+newBus.getCapacity());
		
		etsService.saveServiceType(ac,s,newBus);
		return "redirect:/AdminDashboard";
	}
	
	@GetMapping("/AddSchedule")
	public String addSchedule(Model model,Principal p)
	{
		String username = p.getName();
		Login login = etsService.getLoginDetails(username);
		model.addAttribute("services",etsService.getServiceAndType(etsService.getAdminId(login.getId())));
		model.addAttribute("login",login);
		model.addAttribute("newBus",new AddBusDTO());
		return "/AddSchedule";
	}
	
	@PostMapping("/AddSchedule")
	public String saveSchedule(@ModelAttribute("newBus") AddBusDTO newBus,Principal p)
	{
		String username = p.getName();
		Login login = etsService.getLoginDetails(username);
		etsService.saveSchedule(newBus);
		return "redirect:/AdminDashboard";
	}
	
	@GetMapping("/ReconfigureStops")
	public String reconfigureStops(Principal p,Model model,HttpSession session)
	{
		String username = p.getName();
		Login login = etsService.getLoginDetails(username);
		model.addAttribute("login",login);
		model.addAttribute("newReconfig",new ReconfigureDTO());
		Long admin_id = etsService.getAdminId(login.getId());
		model.addAttribute("stops",etsService.getAllStopsAdmin(admin_id));
		return "/ReconfigureStops";
	}
	
	@PostMapping("/ReconfigureStops")
	public String saveReconfigureStops(@ModelAttribute("newReconfig") ReconfigureDTO config, Principal p,Model model,HttpSession session)
	{
		etsService.updateStops(config);
		
		return "redirect:/AdminDashboard";
	}
	
	
	@GetMapping("/SearchBuses")
	public String search(Model model,String keyword,Principal p)
	{
		Login login = etsService.getLoginDetails(returnUsername());
		System.out.println(keyword);
		if(keyword!=null & keyword!="")
		{
			List<BusDetails> busDetails = etsService.getSchedulesByAdminName(etsService.getAdminId(login.getId()),keyword);
			model.addAttribute("busDetails",busDetails);
		}
		else
		{
			List<BusDetails> busDetails = etsService.getAllSchedulesByAdmin(etsService.getAdminId(login.getId()));
			model.addAttribute("busDetails",busDetails);
		}
		
		return "/SearchBuses";
	}
	
	
	private String returnUsername() {
		SecurityContext securityContext = SecurityContextHolder.getContext();
		UserDetails user = (UserDetails) securityContext.getAuthentication().getPrincipal();
		Login users = etsService.getLoginDetails(user.getUsername());
		return users.getUsername();
	}
	
}
