package practice.pojo;

public class PojoClass1 {

	private String name;
	private int age;
	private PojoClass2 pojoClass2 ;
	
	
	public PojoClass1() {
		
	}
	
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setAge(int age) {
		this.age = age;
	}

	public PojoClass2 getPojoClass2() {
		return pojoClass2;
	}

	public void setPojoClass2(PojoClass2 pojoClass2) {
		this.pojoClass2 = pojoClass2;
	}

	
	
	
}
