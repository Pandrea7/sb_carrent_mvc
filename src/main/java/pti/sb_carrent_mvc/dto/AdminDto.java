package pti.sb_carrent_mvc.dto;

import java.util.List;

public class AdminDto {
	
	private List<ReservationDto> reservationsDto;
	private List<CarDto> carsDto;
	
	
	public AdminDto(List<ReservationDto> reservationsDto, List<CarDto> carsDto) {
		super();
		this.reservationsDto = reservationsDto;
		this.carsDto = carsDto;
	}


	public List<ReservationDto> getReservationsDto() {
		return reservationsDto;
	}


	public void setReservationsDto(List<ReservationDto> reservationsDto) {
		this.reservationsDto = reservationsDto;
	}


	public List<CarDto> getCarsDto() {
		return carsDto;
	}


	public void setCarsDto(List<CarDto> carsDto) {
		this.carsDto = carsDto;
	}
	
	
	

}
