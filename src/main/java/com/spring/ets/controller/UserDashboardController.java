package com.spring.ets.controller;

import java.security.Principal;
import java.sql.Date;
import java.util.List;

import javax.servlet.	http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.ets.entity.BusDetails;
import com.spring.ets.entity.Customer;
import com.spring.ets.entity.Login;
import com.spring.ets.service.ETSService;
import com.spring.ets.entity.NewBookingDTO;

@Controller
public class UserDashboardController {
	
	@Autowired 
	ETSService etsService;

	public UserDashboardController(ETSService etsService) {
		super();
		this.etsService = etsService;
	} 
	
	@GetMapping("/UserDashboard")
	public String showUserDashboard(Model model,Principal p)
	{
		Long loginId = etsService.getLoginDetails(p.getName()).getId();
		model.addAttribute("bookings",etsService.getDetailedBookingsForUser(loginId));
		return "/UserDashboard";
	}
	
	@GetMapping("/BookTickets")
	public String showBookTickets(Model model,Principal p)
	{
		
		String username = p.getName();
		Login login = etsService.getLoginDetails(username);
		
		model.addAttribute("stops",etsService.getAllStops());
		model.addAttribute("newBooking",new NewBookingDTO());
		model.addAttribute("users",etsService.getAllCustomers(login.getId()));
		return "/BookTickets";
	}
	
	@GetMapping("/UserSearch")
	public String showUserSearchEvent(Model model,String keyword,Principal p)
	{	
		Login login = etsService.getLoginDetails(returnUsername());
		model.addAttribute("login",login);
		if(keyword!=null & keyword!="")
		{
			List<BusDetails> busDetails = etsService.getSchedulesByKeyword(keyword);
			model.addAttribute("busDetails",busDetails);
		}
		else
		{
			List<BusDetails> busDetails = etsService.getAllSchedules();
			model.addAttribute("busDetails",busDetails);
		}
		return "/UserSearch";
	}
	

	@GetMapping("/AddCustomer")
	public String showAddCustomer(Model model,Principal p)
	{
		model.addAttribute("newProfile",new Customer());
		return "/AddCustomer";
	}
	
	@GetMapping("/Profiles")
	public String showProfiles(Model model,Principal p)
	{
		model.addAttribute("profiles",etsService.getAllCustomers(etsService.getLoginDetails(p.getName()).getId()));
		return "/Profiles";
	}
	
	@PostMapping("/BookTickets")
	public String bookTicket(Model model,Principal p,@ModelAttribute("newBooking") NewBookingDTO newBooking,HttpSession session)
	{
		// Add null checks for fromId and toId
		if(newBooking.getFromId() == null || newBooking.getToId() == null) {
			session.setAttribute("message2", "Please select both from and to stops");
			return "redirect:/UserDashboard";
		}
		
		String stop_name = etsService.getStopNameById(newBooking.getFromId());
		if(stop_name == null || !stop_name.contains(" @ ")) {
			session.setAttribute("message2", "Invalid stop selected");
			return "redirect:/UserDashboard";
		}
		String service_name = stop_name.split(" @ ")[0];
		List<BusDetails> busDetails = etsService.getAllSchedulesByDate(newBooking.getDate(),service_name);
		
		String fromService = etsService.getStopNameById(newBooking.getFromId()).split(" @ ")[0];
		String toStopName = etsService.getStopNameById(newBooking.getToId());
		if(toStopName == null || !toStopName.contains(" @ ")) {
			session.setAttribute("message2", "Invalid destination stop selected");
			return "redirect:/UserDashboard";
		}
		String toService = toStopName.split(" @ ")[0];
		
		
		if(busDetails.isEmpty()) {
			busDetails = null;
			if(!fromService.equals(toService))
				session.setAttribute("message2", "Select same Bus");
			else
			session.setAttribute("message2", "No schedules for the selected date");
			return "redirect:/UserDashboard";
		}
		
		List<String> selectedOptions = newBooking.getSelectedOptions();
		
		String selected = String.join("@", selectedOptions);
		
		if(!fromService.equals(toService))
		{
			session.setAttribute("message2", "Select same Bus");
			return "redirect:/UserDashboard";
		}
			
		
		String fromStopName = etsService.getStopNameById(newBooking.getFromId()).split(" @ ")[1];
		String toStopNameFinal = etsService.getStopNameById(newBooking.getToId()).split(" @ ")[1];
		
		
		for(int i=0;i<busDetails.size();i++)
		{
			busDetails.get(i).setFromStop(fromStopName);
			busDetails.get(i).setToStop(toStopNameFinal);
			busDetails.get(i).setId((long) i);
			busDetails.get(i).setDate(newBooking.getDate());
			int price = etsService.findPrice(newBooking.getFromId(),newBooking.getToId(),busDetails.get(i).getServiceName(),busDetails.get(i).getRouteId(),busDetails.get(i).getPrice());
			if(price==0)
			{
				session.setAttribute("message", "Selected Stops sequence invalid");
				return "redirect:/UserDashboard";
				
			}
			busDetails.get(i).setPrice(price);
		}
		
		String user = returnUsername();
		Login login = etsService.getLoginDetails(user);
        model.addAttribute("login",login);
        model.addAttribute("users",etsService.getAllCustomers(login.getId()));
		model.addAttribute("busDetails",busDetails);
		model.addAttribute("newBooking", newBooking);
		model.addAttribute( "selected",selected );
		
		return "/BookTickets";
	}
	
	
	@PostMapping("/book")
	public String bookTicketPage(@RequestParam(value = "present" , required = false) String[] present,Model model) {
		
		return "/UserDashboard";	
	}
	
	@GetMapping("/book/{name:[a-zA-Z0-9@-]*}")
	public String bookPage(@PathVariable String name,Principal p,@ModelAttribute("newBooking") NewBookingDTO newBooking ,Model model,HttpSession session) {
		
		try {
			Login login = etsService.getLoginDetails(p.getName());
			List<Customer> users_selected = etsService.getAllCustomers(login.getId());
			String[] args = name.split("@");
			
			// Validate that we have at least 4 arguments
			if(args.length < 4) {
				session.setAttribute("message", "Invalid booking parameters");
				return "redirect:/UserDashboard";
			}
			
			
			int id = Integer.parseInt(args[0]);
			Date date = Date.valueOf(args[1]);
			int fromId = Integer.parseInt(args[2]);
			int toId = Integer.parseInt(args[3]);
		
		
		
			String stop_name = etsService.getStopNameById((long) fromId);
			if(stop_name == null || !stop_name.contains(" @ ")) {
				session.setAttribute("message", "Invalid stop information");
				return "redirect:/UserDashboard";
			}
			String service_name = stop_name.split(" @ ")[0];
			
			List<BusDetails> busDetails = etsService.getAllSchedulesByDate(date,service_name);
			
			if(busDetails.isEmpty() || id >= busDetails.size()) {
				session.setAttribute("message", "No available buses for the selected criteria");
				return "redirect:/UserDashboard";
			}
			
			for(int i=0;i<busDetails.size();i++)
			{
				busDetails.get(i).setId((long) i);
				
				int price = etsService.findPrice((long)fromId,(long)toId,busDetails.get(i).getServiceName(),busDetails.get(i).getRouteId(),busDetails.get(i).getPrice());
				busDetails.get(i).setPrice(price);
			}
			
			
			// Process selected users for booking
			for(int i=4;i<args.length;i++)
			{
				int userIndex = Integer.parseInt(args[i])-1;
				if(userIndex >= 0 && userIndex < users_selected.size()) {
					
					try {
						etsService.saveBooking(busDetails.get(id),users_selected.get(userIndex).getId(),fromId,toId,login.getId());
					} catch (Exception e) {
						System.err.println("DEBUG: Error saving booking for user " + users_selected.get(userIndex).getFirstName() + ": " + e.getMessage());
						e.printStackTrace();
					}
				} else {
				}
			}
			
			session.setAttribute("message", "Bus Booked");
			
			return "redirect:/UserDashboard";
		} catch (Exception e) {
			System.err.println("Error in booking: " + e.getMessage());
			e.printStackTrace();
			session.setAttribute("message", "Error occurred during booking: " + e.getMessage());
			return "redirect:/UserDashboard";
		}
	}
	
	@PostMapping("/AddCustomer")
	public String saveNewCustomer(Model model,Principal p,@ModelAttribute("newProfile") Customer profile,HttpSession session)
	{
		etsService.saveCustomerObj(profile, etsService.getLoginDetails(p.getName()).getId());
		session.setAttribute("message", "Profile added successfully");
		return "/UserDashboard";
	}
	
	private String returnUsername() {
		SecurityContext securityContext = SecurityContextHolder.getContext();
		UserDetails user = (UserDetails) securityContext.getAuthentication().getPrincipal();
		Login users = etsService.getLoginDetails(user.getUsername());
		return users.getUsername();
	}
	
	
}
