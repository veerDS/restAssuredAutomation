package practice.pojo;

public class PojoClass2 {

	private String checkInDate;
	private String checkOutDate;
	private PojoClass3 pojoClass3;
	
	public PojoClass2() {
		
	}
	public String getCheckInDate() {
		return checkInDate;
	}
	public String getCheckOutDate() {
		return checkOutDate;
	}
	public void setCheckInDate(String checkInDate) {
		this.checkInDate = checkInDate;
	}
	public void setCheckOutDate(String checkOutDate) {
		this.checkOutDate = checkOutDate;
	}
	
	public PojoClass3 getPojoClass3() {
		return pojoClass3;
	}

	public void setPojoClass3(PojoClass3 pojoClass3) {
		this.pojoClass3 = pojoClass3;
	}
	
}
