package com.spring.ets.service.impl;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.spring.ets.entity.AddBusDTO;
import com.spring.ets.entity.Address;
import com.spring.ets.entity.Admin;
import com.spring.ets.entity.Booking;
import com.spring.ets.entity.BookingCountDTO;
import com.spring.ets.entity.BookingStatus;
import com.spring.ets.entity.DetailedBookingDTO;
import com.spring.ets.entity.BusDetails;
import com.spring.ets.entity.BusService;
import com.spring.ets.entity.Customer;
import com.spring.ets.entity.Login;
import com.spring.ets.entity.Miles;
import com.spring.ets.entity.PaymentStatus;
import com.spring.ets.entity.PaymentType;
import com.spring.ets.entity.ReconfigureDTO;
import com.spring.ets.entity.RegistrationDTO;
import com.spring.ets.entity.Route;
import com.spring.ets.entity.Schedule;
import com.spring.ets.entity.ServiceType;
import com.spring.ets.entity.Stops;
import com.spring.ets.entity.StopsDTO;
import com.spring.ets.entity.Trip;
import com.spring.ets.service.ETSService;

@Service
public class ETSServiceImpl implements ETSService{
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	private static final String basicQuery ="SELECT * FROM ";

	private static final String saveRegistration ="INSERT INTO login(address_id,username,password,role,age,first_name,last_name,phone_number,gender) values(?,?,?,?,?,?,?,?,?);";
	private static final String saveAddress = "INSERT INTO address(hno,street_name,street_type,zip_code) values(?,?,?,?);";
	private static final String saveAdmin ="INSERT INTO admin(name,login_id) values(?,?);";
	private static final String saveCust = "INSERT INTO customer(first_name,last_name,gender,email_id,age,login,phone_number,address_id) values(?,?,?,?,?,?,?,?);";
	private static final String saveBooking = "INSERT INTO booking(booked_on,price,seat_number,customer_id,login_id,schedule_id,status_id,trip_id) values(?,?,?,?,?,?,?,?);";
	private static final String savePayment = "INSERT INTO payment(booking_id,payment_type_id,status_id) values(?,?,?);";
	private static final String savePaymentType = "INSERT INTO payment_type(type) values('Cash');";
	private static final String savePaymentStatus = "INSERT INTO payment_status(description) values('Pending');";
	private static final String saveRoute = "INSERT INTO route (sequence,mile_from_stop,end_stop_id,start_stop_id) values(?,?,?,?);";
	private static final String saveService = "INSERT INTO service(name,route_id,admin_id) values(?,?,?)";
	private static final String saveSchedule = "INSERT INTO schedule(arrival_time,departure_time,booking_count,end_date,start_date,service_type_id,service_id) values(?,?,0,?,?,?,?)";
	private static final String saveServiceType = "INSERT INTO service_type (ac,cost_per_mile,capacity,name,sleeper,service_id) values(?,?,?,?,?,?)";
	private static final String saveStop = "INSERT INTO stops(name,sequence,admin_id) values(?,?,?)";
	private static final String saveTrip = "INSERT INTO trip(pickup_id,drop_id,schedule_id,cust_id,amount) values(?,?,?,?,?)";
	private static final String saveBookingStatus = "INSERT INTO booking_status(description) values('done')";
	private static final String saveMiles = "INSERT INTO miles(mile_from_stop,stop1_id,stop2_id) values(?,?,?);";
	
	
	
	@Override 
	public Login getLoginDetails(String username)
	{
		return jdbcTemplate.queryForObject(basicQuery+"login WHERE username = '"+username+"' LIMIT 1", (rs,rowNum)->{
					return new Login(rs.getLong("id"),
							rs.getString("username"),
							rs.getString("password"),
							rs.getString("role"),
							rs.getString("first_name"),
							rs.getString("last_name"));
		});
	}

	@Override
	public boolean ifExistsByEmail(String email) {
		try {
			jdbcTemplate.queryForObject(basicQuery+"login WHERE username = '"+email+"' LIMIT 1", (rs,rowNum)->{
				return rs.getString("username");
			});
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public void saveRegistrationDetails(RegistrationDTO newLogin) {
		
		jdbcTemplate.update(saveAddress,newLogin.getAddress().gethNo(),newLogin.getAddress().getStreetName(),newLogin.getAddress().getStreetType(),newLogin.getAddress().getZipCode());
		Long address_id = getAddressByHNo(newLogin.getAddress().gethNo(),newLogin.getAddress().getStreetName());
		String gender;
		if(newLogin.getGender() == 1)
			gender = "M";
		else
			gender = "F";
		jdbcTemplate.update(saveRegistration,address_id,newLogin.getEmailID(),newLogin.getPassword(),newLogin.getRole(),newLogin.getAge(),newLogin.getFirstName(),newLogin.getLastName(),newLogin.getPhoneNumber(),gender);
		Long login_id = getLoginDetails(newLogin.getEmailID()).getId();
		
		if(newLogin.getOption()==1)
			saveAdmin(newLogin.getFirstName(), getLoginDetails(newLogin.getEmailID()).getId());
		else
			jdbcTemplate.update(saveCust,newLogin.getFirstName(),newLogin.getLastName(),gender,newLogin.getEmailID(),newLogin.getAge(),login_id,newLogin.getPhoneNumber(),address_id);
	
	}

	
	@Override
	public Long getAddressByHNo(String HNo,String name)
	{
		Address address = jdbcTemplate.queryForObject(basicQuery+"address where hno='"+HNo+"' and street_name = '"+name+"'", (rs,rowNum)->{
						return new Address(rs.getLong("id"));
		});
		return address.getId();
	}

	
	@Override
	public void saveAdmin(String name,Long id) {
		
		jdbcTemplate.update(saveAdmin,name,id);
		
	}

	@Override
	public Long getAdminId(Long id) {
		Admin admin = jdbcTemplate.queryForObject(basicQuery+"admin where login_id='"+id+"'", (rs,rowNum)->{
			return new Admin(rs.getLong("id"));
		});
		return admin.getId();
	}

	
	@Override
	public void saveCustomer(Customer c,Long address_id,Long login_id)
	{
		jdbcTemplate.update(saveCust,c.getFirstName(),c.getLastName(),c.getGender(),c.getEmailId(),c.getAge(),login_id,c.getPhoneNumber(),address_id);
	}
	
	

	
	@Override
	public void saveCustomerObj(Customer profile, Long login_id) {
		String gender="M";
		if(profile.getGender()=='F')
			gender = "F";
		jdbcTemplate.update(saveAddress,profile.getAddress().gethNo(),profile.getAddress().getStreetName(),profile.getAddress().getStreetType(),profile.getAddress().getZipCode());
		Long address_id = getAddressByHNo(profile.getAddress().gethNo(),profile.getAddress().getStreetName());
		jdbcTemplate.update(saveCust,profile.getFirstName(),profile.getLastName(),gender,profile.getEmailId(),profile.getAge(),login_id,profile.getPhoneNumber(),address_id);;
	}

	@Override
	public List<BookingCountDTO> getBookingCountAdmin(Long adminId) {
		
		String sql = "select s.name as service_name,st.name as service_type,t.start_date as date, count(b.date) as count "
					+ "from service s,service_type st, booking b,trip t "
					+ "where st.id = service_type_id "
					+ "and b.trip_id = t.id and t.service_id = s.id "
					+ "and t.service_type_id = st.id and s.admin_id = "+adminId
					+ " group by b.date"
					+ "ORDER BY  s.id,st.id,t.start_date;";		
		
		List<BookingCountDTO> booking = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new BookingCountDTO(rs.getString("service_name"),
										rs.getString("service_type"),
										rs.getInt("count"),
										rs.getDate("date")
					);
			});
		
		return booking;
	}

	@Override
	public List<BookingCountDTO> getBookingCountUser(Long loginId) {
		
		String sql = "select s.name as service_name,st.name as service_type,t.start_date as date, count(t.start_date) as count "
				+ "from service s, service_type st,booking b,trip t,login l "
				+ "where st.id = service_type_id and b.trip_id = t.id and t.service_id = s.id and t.service_type_id = st.id "
				+ "and l.id = b.login_id and l.id =  " +loginId
				+ " group by t.start_date;";					;
		
		List<BookingCountDTO> booking = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new BookingCountDTO(rs.getString("service_name"),
										rs.getString("service_type"),
										rs.getInt("count"),
										rs.getDate("date")
					);
			});
		
		return booking;
	}

	@Override
	public void saveStop(String stop_name,int sequence,Long adminId) {
		
		jdbcTemplate.update(saveStop,stop_name,sequence,adminId);
	}

	@Override
	public Long getStopIdByName(String stop_name) {
		Stops stop = jdbcTemplate.queryForObject(basicQuery+" stops where name = '"+stop_name+"'", (rs,rowNum)->{
			return new Stops(rs.getLong("id"));
		});
		return stop.getId();
	}
	
	@Override
	public void saveRoute(AddBusDTO newBus,Long end_id,Long start_id) 
	{
		jdbcTemplate.update(saveRoute,newBus.getRoute(),newBus.getTotalMiles(),start_id,end_id);
	}
	
	@Override
	public Long getServiceIdByName(String name) {
		BusService service = jdbcTemplate.queryForObject(basicQuery+"service where name = '"+name+"'", (rs,rowNum)->{
			return new BusService(rs.getLong("id"));
		});
		return service.getId();
	}
	
	@Override
	public Long getServiceTypeIdByName(String name) {
		ServiceType service_type = jdbcTemplate.queryForObject(basicQuery+"service_type where name = '"+name+"'", (rs,rowNum)->{
			return new ServiceType(rs.getLong("id"));
		});
		return service_type.getId();
	}
	
	@Override
	public Long getRouteIdByName(String name) {
		Route route = jdbcTemplate.queryForObject(basicQuery+"route where sequence = '"+name+"'", (rs,rowNum)->{
			return new Route(rs.getLong("id"));
		});
		return route.getId();
	}
	
	@Override
	public Long getRouteIdByService(Long id) {
		Route route = jdbcTemplate.queryForObject(basicQuery+"service where id"+id, (rs,rowNum)->{
			return new Route(rs.getLong("route_id"));
		});
		return route.getId();
	}

	@Override
	public void saveServiceType(String ac, AddBusDTO newBus, String s) {
		
		jdbcTemplate.update(saveServiceType,ac,newBus.getCostPerMile(),newBus.getCapacity(),newBus.getTypeName(),s);
	}

	@Override
	public void saveBus(String ac,String s, AddBusDTO newBus, Long routeId, Long admin_id) {
		
		
		jdbcTemplate.update(saveService,newBus.getName(),routeId,admin_id);
		Long service_id = getServiceIdByName(newBus.getName());
		jdbcTemplate.update(saveServiceType,ac,newBus.getCostPerMile(),newBus.getCapacity(),newBus.getTypeName(),s,service_id);
		Long service_type_id = getServiceTypeIdByName(newBus.getTypeName());
		jdbcTemplate.update(saveSchedule,newBus.getStartTime(),newBus.getEndTime(),newBus.getEndDate(),newBus.getStartDate(),service_type_id,service_id);
		
	}

	@Override
	public List<StopsDTO> getAllStopsAdmin(Long admin_id) {
		List<StopsDTO> stops = jdbcTemplate.query(basicQuery+"stops  where admin_id = " +admin_id, (rs,rowNum)->{
			return new StopsDTO(rs.getLong("id"),
					rs.getString("name"));
		});
		
		return stops;
	}

	@Override
	public List<BusDetails> getAllService() {
		
		String sql = "select s.name as service_name,st.name as service_type,st.cost_per_mile as price,s.start_time as start_time,s.end_time as end_time,s.id as service_id,st.id as service_type_id "
				+ "from service s,service_type st "
				+ "where st.id = s.servicetype_id"
				+ " ORDER BY s.id,st.id";
		
		
		List<BusDetails> buses = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new BusDetails(rs.getString("service_name"),
					rs.getString("service_type"),
					rs.getInt("price"),
					rs.getString("start_time"),
					rs.getString("end_time"),
					rs.getLong("service_id"),
					rs.getLong("service_type_id"));
		});
		
		return buses;
		
	}
	@Override
	public List<BusDetails> getAllSchedulesByDate(Date date,String name) {
		
		String sql = "select s.name as service_name,st.name as service_type,r.id as route_id,"
				+ " sch.start_date as date,(st.cost_per_mile) as price,"
				+ "sch.arrival_time as start_time,sch.departure_time as end_time,sch.id as schedule_id,"
				+ "s.id as service_id ,st.id as service_type_id "
				+ "from service s,service_type st,schedule sch, route r "
				+ "where s.id = sch.service_id and sch.service_type_id =st.id and sch.start_date='"+date+"'"
				+ " and st.service_id = s.id and r.id = s.route_id and s.name = '"+name+"'"
				+ " ORDER BY s.id,st.id";
		
		
		List<BusDetails> buses = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new BusDetails(rs.getString("service_name"),
					rs.getString("service_type"),
					rs.getInt("price"),
					rs.getString("start_time"),
					rs.getString("end_time"),
					rs.getLong("service_id"),
					rs.getLong("service_type_id"),
					rs.getDate("date"),
					rs.getLong("schedule_id"),
					rs.getLong("route_id"));
		});
		
		return buses;
		
	}
	
	@Override
	public List<BusDetails> getAllSchedules() {
		
		String sql = "select s.name as service_name,st.name as service_type,"
				+ " sch.start_date as date,(st.cost_per_mile*r.mile_from_stop) as price,sch.id as schedule_id,"
				+ "sch.arrival_time as start_time,sch.departure_time as end_time,"
				+ "s.id as service_id ,st.id as service_type_id, sch.id as schedule_id "
				+ "from service s,service_type st,schedule sch, route r "
				+ "where s.id = sch.service_id and r.id = s.route_id and sch.service_type_id =st.id "
				+ " and st.service_id = s.id "
				+ " ORDER BY s.id,st.id";
		
		
		List<BusDetails> buses = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new BusDetails(rs.getString("service_name"),
					rs.getString("service_type"),
					rs.getInt("price"),
					rs.getString("start_time"),
					rs.getString("end_time"),
					rs.getLong("service_id"),
					rs.getLong("service_type_id"),
					rs.getDate("date"),
					rs.getLong("schedule_id"));
		});
		
		return buses;
		
	}
	@Override
	public List<BusDetails> getSchedulesByAdminName(Long adminId, String keyword) {
		String sql = "select s.name as service_name,st.name as service_type,sch.id as schedule_id,"
				+ " sch.start_date as date,(st.cost_per_mile*r.mile_from_stop) as price,"
				+ "sch.arrival_time as start_time,sch.departure_time as end_time,"
				+ "s.id as service_id ,st.id as service_type_id "
				+ "from service s,service_type st,schedule sch,admin a,route r "
				+ "where s.id = sch.service_id and r.id = s.route_id and sch.service_type_id =st.id and a.id = "+adminId
				+ " and st.service_id = s.id and a.id = s.admin_id and UPPER(s.name) like UPPER('%"+keyword+"%')"
						+ " ORDER BY s.id,st.id";
		
		
		List<BusDetails> buses = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new BusDetails(rs.getString("service_name"),
					rs.getString("service_type"),
					rs.getInt("price"),
					rs.getString("start_time"),
					rs.getString("end_time"),
					rs.getLong("service_id"),
					rs.getLong("service_type_id"),
					rs.getDate("date"),
					rs.getLong("schedule_id"));
		});
		
		return buses;
	}
	@Override
	public List<BusDetails> getSchedulesByKeyword(String keyword) {
		String sql = "select s.name as service_name,st.name as service_type,sch.id as schedule_id,"
				+ " sch.start_date as date,(st.cost_per_mile*r.mile_from_stop) as price,"
				+ "sch.arrival_time as start_time,sch.departure_time as end_time,"
				+ "s.id as service_id ,st.id as service_type_id "
				+ "from service s,service_type st,schedule sch,admin a,route r "
				+ "	where s.id = sch.service_id and r.id = s.route_id and sch.service_type_id =st.id "
				+ " and st.service_id = s.id and a.id = s.admin_id and UPPER(s.name) like UPPER('%"+keyword+"%')"
				+ " ORDER BY s.id,st.id";
		
		
		List<BusDetails> buses = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new BusDetails(rs.getString("service_name"),
					rs.getString("service_type"),
					rs.getInt("price"),
					rs.getString("start_time"),
					rs.getString("end_time"),
					rs.getLong("service_id"),
					rs.getLong("service_type_id"),
					rs.getDate("date"),
					rs.getLong("schedule_id"));
		});
		
		return buses;
	}
	@Override
	public List<BusDetails> getAllSchedulesByAdmin(Long adminId) {
		
		String sql = "select s.name as service_name,st.name as service_type,sch.id as schedule_id,"
				+ " sch.start_date as date,(st.cost_per_mile*r.mile_from_stop) as price,"
				+ "sch.arrival_time as start_time,sch.departure_time as end_time,"
				+ "s.id as service_id ,st.id as service_type_id "
				+ "from service s,service_type st,schedule sch,admin a,route r "
				+ "	where s.id = sch.service_id and r.id = s.route_id and sch.service_type_id =st.id and a.id = "+adminId
				+ " and st.service_id = s.id and a.id = s.admin_id "
						+ " ORDER BY s.id,st.id";
		
		
		List<BusDetails> buses = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new BusDetails(rs.getString("service_name"),
					rs.getString("service_type"),
					rs.getInt("price"),
					rs.getString("start_time"),
					rs.getString("end_time"),
					rs.getLong("service_id"),
					rs.getLong("service_type_id"),
					rs.getDate("date"),
					rs.getLong("schedule_id"));
		});
		
		return buses;
		
	}
	
	@Override
	public List<Customer> getAllCustomers(Long id) {
		String sql = "SELECT * FROM customer where login = "+id +" ORDER BY id";
		List<Customer> users = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new Customer(
					rs.getLong("id"),
					rs.getString("first_name"),
					rs.getString("last_name")
					);
		});
		return users;
	}

	@Override
	public List<BusDetails> getAllService(Long id) {
		String sql = "select s.name as service_name,st.name as service_type,st.cost_per_mile as price,s.start_time as start_time,s.end_time as end_time,s.id as service_id,st.id as service_type_id "
				+ "from service s,service_type st "
				+ "where st.id = s.servicetype_id and s.admin_id = "+id
				+ " ORDER BY s.id,st.id";
		
		
		List<BusDetails> buses = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new BusDetails(rs.getString("service_name"),
					rs.getString("service_type"),
					rs.getInt("price"),
					rs.getString("start_time"),
					rs.getString("end_time"),
					rs.getLong("service_id"),
					rs.getLong("service_type_id"));
		});
		
		return buses;
	}

	@Override
	public List<BusDetails> getAllServiceKeyword(Long adminId, String keyword) {
		String sql = "select s.name as service_name,st.name as service_type,st.cost_per_mile as price,s.start_time as start_time,s.end_time as end_time,s.id as service_id,st.id as service_type_id "
				+ "from service s,service_type st "
				+ "where st.id = s.servicetype_id and s.admin_id = "+adminId +" and UPPER(s.name) like UPPER('%"+keyword+"%')";
		
		
		List<BusDetails> buses = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new BusDetails(rs.getString("service_name"),
					rs.getString("service_type"),
					rs.getInt("price"),
					rs.getString("start_time"),
					rs.getString("end_time"),
					rs.getLong("service_id"),
					rs.getLong("service_type_id"));
		});
		
		return buses;
	}

	@Override
	public List<BusDetails> getAllServiceKeyword(String keyword) {
		String sql = "select s.name as service_name,st.name as service_type,st.cost_per_mile as price,s.start_time as start_time,s.end_time as end_time,s.id as service_id,st.id as service_type_id "
				+ "from service s,service_type st "
				+ "where st.id = s.servicetype_id  and UPPER(s.name) like UPPER('%"+keyword+"%')";
		
		
		List<BusDetails> buses = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new BusDetails(rs.getString("service_name"),
					rs.getString("service_type"),
					rs.getInt("price"),
					rs.getString("start_time"),
					rs.getString("end_time"),
					rs.getLong("service_id"),
					rs.getLong("service_type_id"));
		});
		
		return buses;
	}

	@Override
	public List<StopsDTO> getAllStops() {
		List<StopsDTO> stops = jdbcTemplate.query(basicQuery+"stops", (rs,rowNum)->{
			return new StopsDTO(rs.getLong("id"),
					rs.getString("name"));
		});
		
		return stops;
	}

	@Override
	public String getStopNameById(Long fromId) {
		Stops stop = jdbcTemplate.queryForObject(basicQuery+" stops where id = "+fromId, (rs,rowNum)->{
			return new Stops(rs.getString("name"));
		});
		return stop.getName();
	}

	@Override
	public void saveBooking(BusDetails busDetails, Long id, int fromId, int toId,Long loginId) {
		
		try {
			
			
			// trip status booking payment_status payment_type payment
			
			LocalDate today = java.time.LocalDate.now();
			Date sysDate = Date.valueOf(today);
			
			// Validate inputs
			if(busDetails == null || busDetails.getScheduleId() == null || id == null || loginId == null) {
				throw new IllegalArgumentException("Invalid booking parameters");
			}
			
			jdbcTemplate.update(saveTrip,fromId,toId,busDetails.getScheduleId(),id,busDetails.getPrice());
			Long tripId = getTripIdByCust(fromId,toId,id);
			
			// Check if booking status already exists, if not create it
			try {
				jdbcTemplate.update(saveBookingStatus);
			} catch (Exception e) {
				// Booking status might already exist, continue
			}
			Long booking_status_id = (long) (maxBookingStatus());
			int seat_number = getBookedByScheduleId(busDetails.getScheduleId())+1;
			jdbcTemplate.update(saveBooking,sysDate,busDetails.getPrice(),seat_number,id,loginId,busDetails.getScheduleId(),booking_status_id,tripId);
			jdbcTemplate.update("UPDATE schedule set booking_count = " +seat_number+" where id = "+busDetails.getScheduleId());
			Long booking_id = getBookingIDByDateTripSeat(busDetails.getScheduleId(),seat_number,id,tripId); 
			
			// Check if payment type already exists, if not create it
			try {
				jdbcTemplate.update(savePaymentType);
			} catch (Exception e) {
				// Payment type might already exist, continue
			}
			Long payment_type_id = maxPaymentType();
			
			// Check if payment status already exists, if not create it
			try {
				jdbcTemplate.update(savePaymentStatus);
			} catch (Exception e) {
				// Payment status might already exist, continue
			}
			Long status_id = maxPaymentStatus();
			jdbcTemplate.update(savePayment,booking_id,payment_type_id,status_id);
			
			
		} catch (Exception e) {
			System.err.println("Error in saveBooking: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Failed to save booking: " + e.getMessage(), e);
		}
	}

	private Long maxPaymentStatus() {
		try {
			PaymentStatus pt = jdbcTemplate.queryForObject("SELECT MAX(id) as id from payment_status", (rs,rowNum)->{
				return new PaymentStatus(rs.getLong("id"));
			});
			return pt != null ? pt.getId() : 1L;
		} catch (Exception e) {
			return 1L;
		}
	}

	private Long maxBookingStatus() {
		try {
			BookingStatus bs = jdbcTemplate.queryForObject("SELECT MAX(id) as id from booking_status", (rs,rowNum)->{
				return new BookingStatus(rs.getLong("id"));
			});
			return bs != null ? bs.getId() : 1L;
		} catch (Exception e) {
			return 1L;
		}
	}

	private Long maxPaymentType() {
		try {
			PaymentType pt = jdbcTemplate.queryForObject("SELECT MAX(id) as id from payment_type", (rs,rowNum)->{
				return new PaymentType(rs.getLong("id"));
			});
			return pt != null ? pt.getId() : 1L;
		} catch (Exception e) {
			return 1L;
		}
	}

	@Override
	public Long getBookingIDByDateTripSeat(Long schedule_id, int seat_number, Long id, Long tripId) {
		Booking booking = jdbcTemplate.queryForObject(basicQuery+" booking where schedule_id = "+schedule_id+" and trip_id = "+tripId+" and seat_number = "+seat_number+" and customer_id = "+id+" LIMIT 1", (rs,rowNum)->{
			return new Booking(rs.getLong("id"));
		});
		
		return booking.getId();
	}

	@Override
	public int getBookedByScheduleId(Long scheduleId) {
		
		Schedule scheduled= jdbcTemplate.queryForObject(basicQuery+"schedule where id = "+ scheduleId, (rs,rowNum)->{
			return new Schedule(rs.getString("booking_count"));
		});
		
		return Integer.parseInt(scheduled.getBookingCount());
	}

	@Override
	public Long getTripIdByCust(int fromId, int toId, Long id) {
		Trip trip = jdbcTemplate.queryForObject(basicQuery+"trip where pickup_id = "+fromId+" and drop_id = "+toId+" LIMIT 1", (rs,rowNum)->{
			return new Trip(rs.getLong("id"));
		});
		
		return trip.getId();
	}

	@Override
	public List<BookingCountDTO> getBookingCountDTOUser(Long loginId)
	{
		String sql = "select s.name as service_name, st.name as service_type, count(b.id) as count, sch.start_date as date \r\n"
				+ "from booking b \r\n"
				+ "inner join trip t on b.trip_id = t.id \r\n"
				+ "inner join schedule sch on b.schedule_id = sch.id \r\n"
				+ "inner join service s on sch.service_id = s.id \r\n"
				+ "inner join service_type st on sch.service_type_id = st.id \r\n"
				+ "where b.login_id = " + loginId + " \r\n"
				+ "group by s.id, st.id, sch.start_date \r\n"
				+ "order by sch.start_date desc;";
		
		List<BookingCountDTO> countDTO = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new BookingCountDTO(rs.getString("service_name"),
					rs.getString("service_type"),
					rs.getInt("count"),
					rs.getDate("date"));
		});
		
		return countDTO;
	}

	@Override
	public List<BookingCountDTO> getBookingCountDTOAdmin(Long AdminId)
	{
		
		// First, let's check if there are any bookings at all
		String debugSql = "select count(*) as total_bookings from booking";
		Integer totalBookings = jdbcTemplate.queryForObject(debugSql, Integer.class);
		
		// Check if admin has any services
		String adminServicesSql = "select count(*) as admin_services from service where admin_id = " + AdminId;
		Integer adminServices = jdbcTemplate.queryForObject(adminServicesSql, Integer.class);
		
		// Let's try a simpler approach - get all bookings and filter by admin
		String simpleSql = "select s.name as service_name, st.name as service_type, count(*) as count, sch.start_date as date " +
				"from booking b " +
				"join trip t on b.trip_id = t.id " +
				"join schedule sch on b.schedule_id = sch.id " +
				"join service s on sch.service_id = s.id " +
				"join service_type st on sch.service_type_id = st.id " +
				"where s.admin_id = " + AdminId + " " +
				"group by s.name, st.name, sch.start_date " +
				"order by sch.start_date desc";
		
		
		List<BookingCountDTO> countDTO;
		try {
			countDTO = jdbcTemplate.query(simpleSql, (rs,rowNum)->{
				BookingCountDTO dto = new BookingCountDTO(rs.getString("service_name"),
						rs.getString("service_type"),
						rs.getInt("count"),
						rs.getDate("date"));
				return dto;
			});
		} catch (Exception e) {
			
			// Alternative approach - get all bookings and filter in Java
			String allBookingsSql = "select s.name as service_name, st.name as service_type, sch.start_date as date, s.admin_id " +
					"from booking b " +
					"join trip t on b.trip_id = t.id " +
					"join schedule sch on b.schedule_id = sch.id " +
					"join service s on sch.service_id = s.id " +
					"join service_type st on sch.service_type_id = st.id";
			
			List<BookingCountDTO> allBookings = jdbcTemplate.query(allBookingsSql, (rs,rowNum)->{
				return new BookingCountDTO(rs.getString("service_name"),
						rs.getString("service_type"),
						1, // count each booking as 1
						rs.getDate("date"),
						rs.getLong("admin_id"));
			});
			
			// Filter by admin ID and group
			countDTO = allBookings.stream()
					.filter(booking -> booking.getAdminId() != null && booking.getAdminId().equals(AdminId))
					.collect(java.util.stream.Collectors.groupingBy(
							booking -> booking.getServiceName() + "|" + booking.getServiceType() + "|" + booking.getDate(),
							java.util.stream.Collectors.summingInt(BookingCountDTO::getCount)))
					.entrySet().stream()
					.map(entry -> {
						String[] parts = entry.getKey().split("\\|");
						return new BookingCountDTO(parts[0], parts[1], entry.getValue(), java.sql.Date.valueOf(parts[2]));
					})
					.collect(java.util.stream.Collectors.toList());
		}
		
		return countDTO;
	}

	@Override
	public List<BusService> getAllBusesAdmin(Long adminId) {
		
		List<BusService> buses= jdbcTemplate.query(basicQuery+"service where admin_id = "+ adminId, (rs,rowNum)->{
			return new BusService(rs.getLong("id"),
					rs.getString("name"));
		});
		return buses;
	}

	

	@Override
	public void saveServiceType(String ac, String s, AddBusDTO newBus) {

		jdbcTemplate.update(saveServiceType,ac,newBus.getCostPerMile(),newBus.getCapacity(),newBus.getTypeName(),s,newBus.getServiceId());
		
	}
	@Override
	public List<BusDetails> getServiceAndType(Long id) {
		
		String sql = "select s.name as service_name,st.name as service_type, st.id as service_type_id, s.id as service_id from service s, service_type st where st.service_id = s.id and s.admin_id = "+id;
		
		List<BusDetails> bus = jdbcTemplate.query(sql, (rs,rowNum)->{
			return new BusDetails(rs.getLong("service_id"),
					rs.getString("service_name"),
					rs.getLong("service_type_id"),
					rs.getString("service_type"));
		});
		
		return bus;
	}
	
	@Override
	public void saveSchedule(AddBusDTO newBus) {

		String[] sT = newBus.getServiceAndType().split("@");
		jdbcTemplate.update(saveSchedule,newBus.getStartTime(),newBus.getEndTime(),newBus.getEndDate(),newBus.getStartDate(),sT[1],sT[0]);
		
	}

	@Override
	public void saveMiles(Long stop1, Long stop2, int miles) {
		jdbcTemplate.update(saveMiles,miles,stop1,stop2);
	}

	@Override
	public int findPrice(Long fromId, Long toId,String name,Long route_id,int price) {
		
		int total_miles=0;
		String sequence = getRouteSequenceById(route_id);
		String fromStop = getStopNameById(fromId).split(" @ ")[1];
		String toStop = getStopNameById(toId).split(" @ ")[1];
		
		
		String[] str = sequence.split("-");
		int start = Arrays.asList(str).indexOf(fromStop);
		int stop = Arrays.asList(str).indexOf(toStop);
		for(int i=start;i<stop-1;i++)
		{
			Long from = getStopIdByName(name +" @ "+str[i]) ;
			Long to = getStopIdByName(name +" @ "+str[i+1]) ;
			total_miles += getMilesByStops(from,to) ;
		}
		
		if(stop-start == 1)
		{
			Long from = getStopIdByName(name +" @ "+str[start]) ;
			Long to = getStopIdByName(name +" @ "+str[stop]) ;
			total_miles = getMilesByStops(from,to);
		}
		
		return price*total_miles;
	}

	@Override
	public int getMilesByStops(Long from, Long to) {
		Miles miles = jdbcTemplate.queryForObject(basicQuery+"miles where stop1_id = "+from+" and stop2_id ="+to, (rs,rowNum)->{
			return new Miles(rs.getInt("mile_from_stop"));
		});
		return miles.getMiles();
	}

	@Override
	public String getRouteSequenceById(Long route_id) {
		Route route = jdbcTemplate.queryForObject(basicQuery+"route where id = "+route_id+"", (rs,rowNum)->{
			return new Route(rs.getString("sequence"));
		});
		return route.getSequence();
	}

	@Override
	public void updateStops(ReconfigureDTO config) {
		
		String[] service= config.getStopName().split(" @ ");		
	}
	
	
	@Override
	public List<DetailedBookingDTO> getDetailedBookingsForAdmin(Long adminId) {
		try {
			String sql = "SELECT " +
				"b.id as booking_id, " +
				"s.name as service_name, " +
				"st.name as service_type, " +
				"from_stop.name as from_stop, " +
				"to_stop.name as to_stop, " +
				"r.sequence as route_details, " +
				"CONCAT(l.first_name, ' ', l.last_name) as user_name, " +
				"l.username as user_email, " +
				"sch.start_date as date, " +
				"1 as count, " +
				"b.price as price, " +
				"sch.departure_time as start_time, " +
				"sch.arrival_time as end_time " +
				"FROM booking b " +
				"JOIN trip t ON b.trip_id = t.id " +
				"JOIN schedule sch ON b.schedule_id = sch.id " +
				"JOIN service s ON sch.service_id = s.id " +
				"JOIN service_type st ON sch.service_type_id = st.id " +
				"JOIN route r ON s.route_id = r.id " +
				"JOIN stops from_stop ON t.pickup_id = from_stop.id " +
				"JOIN stops to_stop ON t.drop_id = to_stop.id " +
				"JOIN customer c ON b.customer_id = c.id " +
				"JOIN login l ON c.login = l.id " +
				"WHERE s.admin_id = ? " +
				"ORDER BY sch.start_date DESC, b.id DESC";
			
			return jdbcTemplate.query(sql, new Object[]{adminId}, (rs, rowNum) -> 
				new DetailedBookingDTO(
					rs.getLong("booking_id"),
					rs.getString("service_name"),
					rs.getString("service_type"),
					rs.getString("from_stop"),
					rs.getString("to_stop"),
					rs.getString("route_details"),
					rs.getString("user_name"),
					rs.getString("user_email"),
					rs.getDate("date"),
					rs.getInt("count"),
					rs.getDouble("price"),
					rs.getString("start_time"),
					rs.getString("end_time")
				));
		} catch (Exception e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}
	
	@Override
	public List<DetailedBookingDTO> getDetailedBookingsForUser(Long userId) {
		try {
			String sql = "SELECT " +
				"b.id as booking_id, " +
				"s.name as service_name, " +
				"st.name as service_type, " +
				"from_stop.name as from_stop, " +
				"to_stop.name as to_stop, " +
				"r.sequence as route_details, " +
				"CONCAT(l.first_name, ' ', l.last_name) as user_name, " +
				"l.username as user_email, " +
				"sch.start_date as date, " +
				"1 as count, " +
				"b.price as price, " +
				"sch.departure_time as start_time, " +
				"sch.arrival_time as end_time " +
				"FROM booking b " +
				"JOIN trip t ON b.trip_id = t.id " +
				"JOIN schedule sch ON b.schedule_id = sch.id " +
				"JOIN service s ON sch.service_id = s.id " +
				"JOIN service_type st ON sch.service_type_id = st.id " +
				"JOIN route r ON s.route_id = r.id " +
				"JOIN stops from_stop ON t.pickup_id = from_stop.id " +
				"JOIN stops to_stop ON t.drop_id = to_stop.id " +
				"JOIN customer c ON b.customer_id = c.id " +
				"JOIN login l ON c.login = l.id " +
				"WHERE l.id = ? " +
				"ORDER BY sch.start_date DESC, b.id DESC";
			
			return jdbcTemplate.query(sql, new Object[]{userId}, (rs, rowNum) -> 
				new DetailedBookingDTO(
					rs.getLong("booking_id"),
					rs.getString("service_name"),
					rs.getString("service_type"),
					rs.getString("from_stop"),
					rs.getString("to_stop"),
					rs.getString("route_details"),
					rs.getString("user_name"),
					rs.getString("user_email"),
					rs.getDate("date"),
					rs.getInt("count"),
					rs.getDouble("price"),
					rs.getString("start_time"),
					rs.getString("end_time")
				));
		} catch (Exception e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}
	
}