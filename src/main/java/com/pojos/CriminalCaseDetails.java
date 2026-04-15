package com.pojos;

import com.poiji.annotation.ExcelCellName;
import com.poiji.annotation.ExcelRow;

public class CriminalCaseDetails {

	@ExcelRow                    
    public int rowIndex;
	
	@ExcelCellName("noRecords") 
	public int noRecords;
	
	@ExcelCellName("charge_type")    
	public String charge_type;
	
	@ExcelCellName("count_of_charges")   
	public int count_of_charges;
	
	@ExcelCellName("case_number") 
	public int case_number;
	
	@ExcelCellName("felony_or_misdemenor") 
	public String felony_or_misdemenor;
	
	@ExcelCellName("conviction_status") 
	public int conviction_status;
	
	@ExcelCellName("state_code") 
	public String state_code;
	
	@ExcelCellName("county_name") 
	public String county_name;
}
