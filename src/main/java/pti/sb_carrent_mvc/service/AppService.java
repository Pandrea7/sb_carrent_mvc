package pti.sb_carrent_mvc.service;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import pti.sb_carrent_mvc.db.CarRepository;
import pti.sb_carrent_mvc.db.ReservationRepository;
import pti.sb_carrent_mvc.dto.AdminDto;
import pti.sb_carrent_mvc.dto.CarDto;
import pti.sb_carrent_mvc.dto.ErrorDto;
import pti.sb_carrent_mvc.dto.ResDto;
import pti.sb_carrent_mvc.dto.ReservationDto;
import pti.sb_carrent_mvc.model.Car;
import pti.sb_carrent_mvc.model.Reservation;


@Service
public class AppService {

	private CarRepository carRepository;
	private ReservationRepository resRepository;
	
	@Value("${admin.apiKey1}")
	private String apiKey1;

    @Value("${admin.apiKey2}")
    private String apiKey2;
	
  
	@Autowired
	public AppService(CarRepository carRepository, ReservationRepository resRepository) {
		super();
		this.carRepository = carRepository;
		this.resRepository = resRepository;
	}

	
	
	public boolean isApiKeyValid(String apiKey) {
		
		boolean valid = false;
		
		if((apiKey != null) && (apiKey.equals(apiKey1) || apiKey.equals(apiKey2))) {			
			valid = true;
		}
        return valid;
    }
	
	
	
	public ResDto getAvailableCars(LocalDate startDate, LocalDate endDate) {
	
		ResDto resDto = null;
		
		List<Car> activeCars = carRepository.findActiveCars();
				
		List<Reservation> reservationsFromTo = resRepository.findReservationsByDateRange(startDate, endDate);
	    
		List<Integer> reservedCarIds = new ArrayList<>();
	    
			for (Reservation res : reservationsFromTo) {
				reservedCarIds.add(res.getCarId());
	    }
		
		List<CarDto> availableCars = new ArrayList<>();
		
		for (Car car : activeCars) {
		    
			if (!reservedCarIds.contains(car.getId())) {
		        
				CarDto carDto = carToCarDto(car);
				
		        availableCars.add(carDto);
		    }
		}
			
		resDto = new ResDto(availableCars, startDate, endDate, 0, 0);
		
		return resDto;		
	}



	public ResDto showReservationForm(int carId, LocalDate startDate, LocalDate endDate) {

		ResDto resDto = null;
		
		Optional<Car> optCar = carRepository.findById(carId);
		
		if (optCar.isEmpty() == false) {
		    
			Car car = optCar.get();
			
			CarDto carDto = carToCarDto(car);
			
			long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;
			
			long totalFee = days * car.getFee();
					
			List<CarDto> carsDto = new ArrayList<>();
			carsDto.add(carDto);
			
			resDto = new ResDto(
			        carsDto,
			        startDate,
			        endDate,
			        days,
			        totalFee);
		}
	
		return resDto;
	}



	public ErrorDto saveReservation(String userName, String userAddress, String userEmail, 
						String userPhone, LocalDate startDate, LocalDate endDate, int carId) {
		
		
		ErrorDto errorDto = null;
		
		List<Reservation> overlaps = resRepository.findOverlappingReservations(carId, startDate, endDate);

	    if (overlaps.isEmpty() == false) {
	        errorDto = new ErrorDto(0);
	    }
	    else {
	    	Reservation newRes = new Reservation();
	 	    newRes.setUserName(userName);
	 	    newRes.setUserAddress(userAddress);
	 	    newRes.setUserEmail(userEmail);
	 	    newRes.setUserPhone(userPhone);
	 	    newRes.setStartDate(startDate);
	 	    newRes.setEndDate(endDate);
	 	    newRes.setCarId(carId);

	 	    resRepository.save(newRes);
	 	    
	 	    errorDto = new ErrorDto(1);
	    }
		
		return errorDto;
	}


	
	private CarDto carToCarDto(Car car) {
		
		CarDto carDto = new CarDto(
	        car.getId(),
	        car.getType(),
	        car.getPlateNumber(),
	        car.getColor(),
	        car.getFee(),
	        null);
		
		
		return carDto;
	}
	

	
	public AdminDto getAdminDto(String apiKey) {
				
		AdminDto adminDto = null;
		
		if (isApiKeyValid(apiKey)) {         
	
			Iterable<Car> cars = carRepository.findAll();
			
			List<Car> carList = new ArrayList<>();
		    
			for (Car car : cars) {
		        carList.add(car);
		    }
	    
			List<CarDto> carsDto = new ArrayList<>();
		   
			for (Car car : carList) {
		        
				CarDto carDto = carToCarDto(car);
				
		        carsDto.add(carDto);
		    }
	
		    Iterable<Reservation> reservations = resRepository.findAll();
		   
		    List<ReservationDto> reservationsDto = new ArrayList<>();
		    
		    for (Reservation res : reservations) {
		        
		    	Car car = null;
		        for (Car currentCar : carList) {
		            if (currentCar.getId() == res.getCarId()) {
		                car = currentCar;
		                break;
		            }
		        }
		        
		        CarDto carDto = carToCarDto(car);
	
		        ReservationDto resDto = new ReservationDto(
		            carDto,
		            res.getStartDate(),
		            res.getEndDate(),
		            res.getUserName(),
		            res.getUserAddress(),
		            res.getUserEmail(),
		            res.getUserPhone());
		        
		        reservationsDto.add(resDto);
		    }	
		    adminDto = new AdminDto(reservationsDto, carsDto);
		}
	    
	    return adminDto;
	}



	public AdminDto addCar(String apiKey, String type, String plateNumber, 
						String color, boolean active, int fee) {

		AdminDto adminDto = null;
		
		if (isApiKeyValid(apiKey)) {
			
			Car newCar = new Car();
			
			updateCar(newCar, type, plateNumber, color, active, fee);
	
		    carRepository.save(newCar);
			
			adminDto = getAdminDto(apiKey);
		}
			
		return adminDto;
	}



	public CarDto loadCarDto(String apiKey, int carId) {

		CarDto carDto = null;
		
		if (isApiKeyValid(apiKey)) {
				
			Optional<Car> optCar = carRepository.findById(carId);
	
		    if (optCar.isEmpty() == false) {
		       
		    	Car car = optCar.get();
		        
		    	carDto = carToCarDto(car);
		    }
		}
		
		return carDto;
	}


	
	private void updateCar(Car car, String type, String plateNumber, 
						String color, boolean active, int fee) {
	    
		car.setType(type);
	    car.setPlateNumber(plateNumber);
	    car.setColor(color);
	    car.setActive(active);
	    car.setFee(fee);
	}
	
	
	

	public AdminDto editCar(String apiKey, int carId, String type, 
			String plateNumber, String color, boolean active, int fee) {

		AdminDto adminDto = null;
		
		if (isApiKeyValid(apiKey)) {
		
			Optional<Car> optCar = carRepository.findById(carId);
	
		    if (optCar.isEmpty() == false) {
		        
		    	Car car = optCar.get();
		    	
		    	if(active || !resRepository.findFutureReservationsByCarId(carId)) {
		    		updateCar(car, type, plateNumber, color, active, fee);	    		
			        carRepository.save(car);
		    	}	        
		    }	
		    adminDto = getAdminDto(apiKey);	    
		}	
		return adminDto;
	}



	public AdminDto uploadImage(String apiKey, int carId, MultipartFile file) throws IOException {

		AdminDto adminDto = null;
		
		if (isApiKeyValid(apiKey)) {
			
			Optional<Car> optCar = carRepository.findById(carId);
		
			if (optCar.isEmpty() == false) {
		        
		    	Car car = optCar.get();
		    	
		    	byte[] bFile = file.getBytes();
                car.setImage(bFile);
                carRepository.save(car);     
			
			}			    	
		    adminDto = getAdminDto(apiKey);	    		    	    
		}	
		return adminDto;
	}

}
