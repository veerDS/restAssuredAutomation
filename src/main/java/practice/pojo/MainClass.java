package practice.pojo;

import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;


public class MainClass {

	public static void main(String[] args) throws Exception {
		// create object of 2 classes
		PojoClass1 pojo1=new PojoClass1();
		PojoClass2 pojo2=new PojoClass2();
		PojoClass3 pojo3=new PojoClass3();
		// set values using setters
		pojo1.setName("Veer");
		pojo1.setAge(32);
		
		pojo2.setCheckInDate("20/03/2026");
		pojo2.setCheckOutDate("22/03/2026");
		
		pojo3.setItems(List.of("Lunch","Dinner"));
		// injecting class 2 into class 1 object
		pojo1.setPojoClass2(pojo2);
		pojo2.setPojoClass3(pojo3);
		// serialization
		ObjectMapper objectMapper=new ObjectMapper();
		String requestBody=objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(pojo1);
		
		System.out.println(requestBody);
		
		// de serialization
		
		PojoClass1 obj=objectMapper.readValue(requestBody, PojoClass1.class);
		System.out.println(obj.getPojoClass2().getCheckOutDate());
		
		System.out.println(obj.getPojoClass2().getPojoClass3().getItems().get(0));

	}

}
