package com.pojos;

import com.poiji.annotation.ExcelCellName;
import com.poiji.annotation.ExcelRow;

public class CustomerInfo {

	@ExcelRow                    
    public int rowIndex;
	
	@ExcelCellName("customer_name") 
	public String customer_name;
	
	@ExcelCellName("master_company_name")    
	public String master_company_name;
	
	@ExcelCellName("client_code")   
	public int client_code;
	
	@ExcelCellName("contact_name") 
	public String contact_name;
	
	@ExcelCellName("contact_username") 
	public String contact_username;
	
	@ExcelCellName("contact_password") 
	public String contact_password;
	
	@ExcelCellName("employee_user_name") 
	public String employee_user_name;
	
	@ExcelCellName("employee_password") 
	public String employee_password;
}
