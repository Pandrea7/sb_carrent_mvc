package pti.sb_carrent_mvc.controller;

import java.io.IOException;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import pti.sb_carrent_mvc.dto.AdminDto;
import pti.sb_carrent_mvc.dto.CarDto;
import pti.sb_carrent_mvc.dto.EditCarDto;
import pti.sb_carrent_mvc.dto.ErrorDto;
import pti.sb_carrent_mvc.dto.ResDto;
import pti.sb_carrent_mvc.service.AppService;


@Controller
public class AppController {
	
private AppService service;

	
	@Autowired
	public AppController(AppService service) {
		super();
		this.service = service;
	}

	
		
	@GetMapping("/")
	public String showHomePage() {
		
		return "cars.html";
	}
	
	
	
	@GetMapping("/cars")
	public String getAvailableCars(
	        @RequestParam("startDate") LocalDate startDate,
	        @RequestParam("endDate") LocalDate endDate,
			Model model){
		
	    ResDto resDto = service.getAvailableCars(startDate, endDate); 
	    model.addAttribute("resDto", resDto);
	  
	    return "cars.html";
	}
	
	
	
	@PostMapping("/cars/startres")
	public String showReservationForm(
	        @RequestParam ("carId") int carId,
	        @RequestParam("startDate") LocalDate startDate,
	        @RequestParam("endDate") LocalDate endDate,
	        Model model) {

	    ResDto resDto = service.showReservationForm(carId, startDate, endDate);
	    model.addAttribute("resDto", resDto);
	    
	    return "carres.html";
	}
	
	
	
	@PostMapping("/car/finalizeres")
	public String finalizeReservation(
	        @RequestParam("userName") String userName,
	        @RequestParam("userAddress") String userAddress,
	        @RequestParam("userEmail") String userEmail,
	        @RequestParam("userPhone") String userPhone,
	        @RequestParam("startDate") LocalDate startDate,
	        @RequestParam("endDate") LocalDate endDate,
	        @RequestParam("carId") int carId,
	        Model model) {
	    
	    ErrorDto errorDto = service.saveReservation(
	    		userName, userAddress, userEmail, userPhone,
	    		startDate, endDate, carId);

	    model.addAttribute("errorDto", errorDto);
	    
	    return "end.html";
	}
	
	
	
	
	@GetMapping("/admin")
    public String loadAdminPage(
    		@RequestParam("apiKey") String apiKey, 
    		Model model) {
        
		AdminDto adminDto = service.getAdminDto(apiKey);
        model.addAttribute("adminDto", adminDto);
        
        return "admin.html";
    }
	
	
	
	@PostMapping("/admin/car/add")
	public String addCar(
	        @RequestParam("apiKey") String apiKey,
	        @RequestParam("type") String type,
	        @RequestParam("plateNumber") String plateNumber,
	        @RequestParam("color") String color,
	        @RequestParam("active") boolean active,
	        @RequestParam("fee") int fee,
	        Model model) {

	    AdminDto adminDto = service.addCar(apiKey, type, plateNumber, color, active, fee);
	    model.addAttribute("adminDto", adminDto);
	   
	    return "admin.html";
	}
	
	
	
	
	@GetMapping("/admin/car/edit/start")
	public String loadCarForEdit(
	        @RequestParam("apiKey") String apiKey,
	        @RequestParam("carId") int carId,
	        Model model) {

	    CarDto carDto = service.loadCarDto(apiKey, carId);
	    EditCarDto editCarDto = new EditCarDto(carDto, apiKey);
	    model.addAttribute("editCarDto", editCarDto);

	    return "admin_editcar.html";
	}
	
	
	
	
	@PostMapping("/admin/car/edit/finish")
	public String editCar(
	        @RequestParam("apiKey") String apiKey,
	        @RequestParam("carId") int carId,
	        @RequestParam("type") String type,
	        @RequestParam("plateNumber") String plateNumber,
	        @RequestParam("color") String color,
	        @RequestParam("active") boolean active,
	        @RequestParam("fee") int fee,
	        Model model) {

	    AdminDto adminDto = service.editCar(apiKey, carId, type, plateNumber, color, active, fee);
	    model.addAttribute("adminDto", adminDto);

	    return "admin.html";
	}
	
	
	
	
	@PostMapping("/admin/car/edit/uploadimage")
	public String uploadImage(
			@RequestParam("apiKey") String apiKey,
	        @RequestParam("carId") int carId,
	        @RequestParam("imageFile") MultipartFile file,        
	        Model model) throws IOException{
	    
		AdminDto adminDto = service.uploadImage(apiKey, carId, file);
	    model.addAttribute("adminDto", adminDto);
	    
	    return "admin.html";
	}
	
}
