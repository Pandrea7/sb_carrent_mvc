package pti.sb_carrent_mvc.dto;

public class EditCarDto {

	private CarDto carDto;
    private String apiKey;
	
    
    public EditCarDto(CarDto carDto, String apiKey) {
		super();
		this.carDto = carDto;
		this.apiKey = apiKey;
	}
	
	
	public CarDto getCarDto() {
		return carDto;
	}
	public void setCarDto(CarDto carDto) {
		this.carDto = carDto;
	}
	public String getApiKey() {
		return apiKey;
	}
	public void setApiKey(String apiKey) {
		this.apiKey = apiKey;
	}
    
    
    
}
