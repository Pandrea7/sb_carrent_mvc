package pti.sb_carrent_mvc.dto;

import java.time.LocalDate;
import java.util.List;

public class ResDto {
	
	private List<CarDto> carsDto;
	private LocalDate startDate;
	private LocalDate endDate;
	private long days;
	private long totalFee;
	
	
	public ResDto(List<CarDto> carsDto, LocalDate startDate, LocalDate endDate, long days, long totalFee) {
		super();
		this.carsDto = carsDto;
		this.startDate = startDate;
		this.endDate = endDate;
		this.days = days;
		this.totalFee = totalFee;
	}
	
	
	public List<CarDto> getCarsDto() {
		return carsDto;
	}
	
	public void setCarsDto(List<CarDto> carsDto) {
		this.carsDto = carsDto;
	}
	
	public LocalDate getStartDate() {
		return startDate;
	}
	
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	
	public long getDays() {
		return days;
	}
	
	public void setDays(long days) {
		this.days = days;
	}
	
	public long getTotalFee() {
		return totalFee;
	}
	
	public void setTotalFee(long totalFee) {
		this.totalFee = totalFee;
	}

}
