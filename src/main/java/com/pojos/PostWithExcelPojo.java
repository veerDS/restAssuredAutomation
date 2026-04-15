package com.pojos;

import java.util.Date;

import com.poiji.annotation.ExcelCellName;
import com.poiji.annotation.ExcelRow;

public class PostWithExcelPojo {

	@ExcelRow                    
    public int rowIndex;
	
	@ExcelCellName("firstname")    
	public String firstname;
	
	@ExcelCellName("lastname")    
	public String lastname;
	
	@ExcelCellName("totalprice")   
	public int totalprice;
	
	@ExcelCellName("depositpaid") 
	public boolean depositpaid;
	
	@ExcelCellName("additionalneeds") 
	public String additionalneeds;
	
	@ExcelCellName("checkin") 
	public Date checkin;
	
	@ExcelCellName("checkout") 
	public Date checkout;

	@Override
	public String toString() {
		return "PostWithExcelPojo [firstname=" + firstname + ", lastname=" + lastname + ", totalprice=" + totalprice
				+ ", depositpaid=" + depositpaid + ", additionalneeds=" + additionalneeds + ", checkin=" + checkin
				+ ", checkout=" + checkout + "]";
	}
}
