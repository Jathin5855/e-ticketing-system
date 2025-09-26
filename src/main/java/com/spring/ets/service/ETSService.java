package com.spring.ets.service;

import java.sql.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.spring.ets.entity.Customer;
import com.spring.ets.entity.Login;
import com.spring.ets.entity.ReconfigureDTO;
import com.spring.ets.entity.RegistrationDTO;
import com.spring.ets.entity.StopsDTO;
import com.spring.ets.entity.AddBusDTO;
import com.spring.ets.entity.BookingCountDTO;
import com.spring.ets.entity.BusDetails;
import com.spring.ets.entity.BusService;
import com.spring.ets.entity.DetailedBookingDTO;

@Service
public interface ETSService {

	Login getLoginDetails(String username);

	boolean ifExistsByEmail(String email);

	void saveRegistrationDetails(RegistrationDTO newLogin);

	Long getAddressByHNo(String HNo, String name);
    
	void saveAdmin(String name,Long id);

	Long getAdminId(Long id);

	void saveCustomer(Customer c, Long address_id, Long login_id);


	void saveCustomerObj(Customer profile, Long login_id);

	List<BookingCountDTO> getBookingCountAdmin(Long adminId);

	void saveStop(String stop_name,int i, Long adminId);

	Long getStopIdByName(String stop_name);

	void saveRoute(AddBusDTO newBus, Long end_id, Long start_id);

	Long getRouteIdByName(String name);

	void saveServiceType(String ac, AddBusDTO newBus, String s);

	Long getServiceIdByName(String name);


	List<BookingCountDTO> getBookingCountUser(Long loginId);

	List<StopsDTO> getAllStopsAdmin(Long admin_id);

	List<BusDetails> getAllService();

	List<Customer> getAllCustomers(Long id);

	List<BusDetails> getAllService(Long id);

	List<BusDetails> getAllServiceKeyword(Long adminId, String keyword);

	List<BusDetails> getAllServiceKeyword(String keyword);

	List<StopsDTO> getAllStops();

	String getStopNameById(Long fromId);

	void saveBus(String ac, String s, AddBusDTO newBus, Long routeId, Long admin_id);

	Long getServiceTypeIdByName(String name);

	List<BusDetails> getAllSchedules();

	List<BusDetails> getAllSchedulesByDate(Date date, String name);

	List<BusDetails> getAllSchedulesByAdmin(Long adminId);

	List<BusDetails> getSchedulesByAdminName(Long adminId, String keyword);

	List<BusDetails> getSchedulesByKeyword(String keyword);


	Long getTripIdByCust(int fromId, int toId, Long id);

	void saveBooking(BusDetails busDetails, Long id, int fromId, int toId, Long loginId);

	int getBookedByScheduleId(Long scheduleId);

	List<BookingCountDTO> getBookingCountDTOUser(Long loginId);

	List<BookingCountDTO> getBookingCountDTOAdmin(Long AdminId);

	List<BusService> getAllBusesAdmin(Long adminId);

	void saveServiceType(String ac, String s, AddBusDTO newBus);

	Long getRouteIdByService(Long id);

	List<BusDetails> getServiceAndType(Long id);

	void saveSchedule(AddBusDTO newBus);

	void saveMiles(Long stop1, Long stop2, int miles);

	Long getBookingIDByDateTripSeat(Long schedule_id, int seat_number, Long id, Long tripId);

	int findPrice(Long fromId, Long toId,String name,Long route_id,int price);

	String getRouteSequenceById(Long route_id);

	int getMilesByStops(Long from, Long to);

	void updateStops(ReconfigureDTO config);

	
	List<DetailedBookingDTO> getDetailedBookingsForAdmin(Long adminId);
	
	List<DetailedBookingDTO> getDetailedBookingsForUser(Long userId);

}
