package pti.sb_carrent_mvc.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import pti.sb_carrent_mvc.dto.CarDto;
import pti.sb_carrent_mvc.dto.ErrorDto;
import pti.sb_carrent_mvc.dto.ResDto;
import pti.sb_carrent_mvc.dto.ReservationRequestDto;
import pti.sb_carrent_mvc.service.AppService;

@RestController
public class RestAppController {

	private AppService service;

	@Autowired
	public RestAppController(AppService service) {
		super();
		this.service = service;
	}
	
	
	
	@GetMapping("/available_cars")
	public List<CarDto> getAvailableCars(
			@RequestParam("startDate") LocalDate startDate,
			@RequestParam("endDate") LocalDate endDate){
		
			
		ResDto resDto = service.getAvailableCars(startDate, endDate);
		List<CarDto> carDtoList = resDto.getCarsDto();
		
		return carDtoList;
	}
	
	
	
	@PostMapping("/reservation")
	public ErrorDto makeReservation(@RequestBody ReservationRequestDto resReqDto) {
	    
		ErrorDto errorDto = service.saveReservation(
				resReqDto.getUserName(),
				resReqDto.getUserAddress(),
				resReqDto.getUserEmail(),
				resReqDto.getUserPhone(),
				resReqDto.getStartDate(),
				resReqDto.getEndDate(),
				resReqDto.getCarId());
		
		return errorDto;
	}
}
