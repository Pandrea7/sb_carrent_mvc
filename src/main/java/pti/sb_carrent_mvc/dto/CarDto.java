package pti.sb_carrent_mvc.dto;


public class CarDto {

	private int id;	
	private String type;	
	private String plateNumber;	
	private String color;	
	private int fee;
	private String imageBase64;
	
	
	public CarDto(int id, String type, String plateNumber, String color, int fee, String imageBase64) {
		super();
		this.id = id;
		this.type = type;
		this.plateNumber = plateNumber;
		this.color = color;
		this.fee = fee;
		this.imageBase64 = imageBase64;
	}


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getPlateNumber() {
		return plateNumber;
	}

	public void setPlateNumber(String plateNumber) {
		this.plateNumber = plateNumber;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getFee() {
		return fee;
	}

	public void setFee(int fee) {
		this.fee = fee;
	}

	public String getImageBase64() {
		return imageBase64;
	}

	public void setImageBase64(String imageBase64) {
		this.imageBase64 = imageBase64;
	}

	
}
