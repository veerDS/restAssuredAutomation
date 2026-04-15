package com.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.poiji.bind.Poiji;
import com.poiji.option.PoijiOptions;
import com.poiji.option.PoijiOptions.PoijiOptionsBuilder;

public class ReadExcel {

	String fileName;
	String sheetName;
	Class objectName;
	Workbook workbook;
	Sheet sheet;
	
	public ReadExcel(String fileName, String sheetName, Class objectName) throws IOException {
		super();
		this.fileName = fileName;
		this.sheetName = sheetName;
		this.objectName = objectName;
		File file = new File((String) (System.getProperty("user.dir") + "\\src\\test\\resources\\"+fileName));
		FileInputStream inputStream = new FileInputStream(file);
		workbook = new XSSFWorkbook(inputStream);
		sheet = workbook.getSheet(sheetName);
		inputStream.close();
	}

	

	public ReadExcel(String fileName, String sheetName) throws IOException{
		this.fileName = fileName;
		this.sheetName = sheetName;
		File file = new File((String) (System.getProperty("user.dir") + "\\src\\test\\resources\\"+fileName));
		FileInputStream inputStream = new FileInputStream(file);
		workbook = new XSSFWorkbook(inputStream);
		sheet = workbook.getSheet(sheetName);
		inputStream.close();

	}



	public  HashMap<String, String> readDataFromSheetInToMap(int keyPosition,int valuePosition)
			throws IOException, FileNotFoundException {

		HashMap<String, String> map = new HashMap<String, String>();
		map.clear();
		for (int i = 1; i <= sheet.getLastRowNum(); i++) {
			map.putIfAbsent(sheet.getRow(i).getCell(keyPosition, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).getStringCellValue(),
					sheet.getRow(i).getCell(valuePosition, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).getStringCellValue());
		}

		return map;
	}

	// returns the row count in a sheet
	public int getRowCount(){
		int index = workbook.getSheetIndex(sheetName);
		if(index==-1)
			return 0;
		else{
			sheet = workbook.getSheetAt(index);
			int number=sheet.getLastRowNum()+1;
			return number;
		}

	}

	// returns the row count in a sheet
	public int getColumnCount(){
		int index = workbook.getSheetIndex(sheetName);
		if(index==-1)
			return 0;
		else{
			sheet = workbook.getSheetAt(index);

			int number=sheet.getRow(0).getPhysicalNumberOfCells();
			return number;
		}

	}

	// returns the data from a cell
	public String getCellData(int colNum,int rowNum){
		try{
			if(rowNum <=0)
				return "";

			int index = workbook.getSheetIndex(sheetName);

			if(index==-1)
				return "";


			sheet = workbook.getSheetAt(index);
			Row row = sheet.getRow(rowNum-1);
			if(row==null)
				return "";
			Cell cell = row.getCell(colNum);
			if(cell==null)
				return "";

			if(cell.getCellType()==CellType.STRING)
				return cell.getStringCellValue();
			else if(cell.getCellType()==CellType.NUMERIC || cell.getCellType()==CellType.FORMULA ){

				String cellText  = String.valueOf(cell.getNumericCellValue());
				if (DateUtil.isCellDateFormatted(cell)) {
					// format in form of M/D/YY
					double d = cell.getNumericCellValue();

					Calendar cal =Calendar.getInstance();
					cal.setTime(DateUtil.getJavaDate(d));
					cellText =
							(String.valueOf(cal.get(Calendar.YEAR))).substring(2);
					cellText = cal.get(Calendar.MONTH)+1 + "/" +
							cal.get(Calendar.DAY_OF_MONTH) + "/" +
							cellText;
				}

				return cellText;
			}else if(cell.getCellType()==CellType.BLANK)
				return "";
			else 
				return String.valueOf(cell.getBooleanCellValue());
		}
		catch(Exception e){

			e.printStackTrace();
			return "row "+rowNum+" or column "+colNum +" does not exist  in xls";
		}
	}
	
	public Map getRowDataInMap(int rowToFetch) {
		if(rowToFetch <=1)
			return null;
		
		int totalRows = getRowCount();
		int totalColumns= getColumnCount();
		
		HashMap<Object, Object> map = new HashMap();
		for(int col=0; col<totalColumns; col++) {
			map.put(getCellData(col, 1), getCellData(col, rowToFetch));
		}
		return map;
	}
	
	public List<HashMap<Object, Object>> getAllRowListInMap() {
		int totalRows = getRowCount();
		int totalColumns= getColumnCount();
		List<HashMap<Object, Object>> dataList = new ArrayList<HashMap<Object, Object>>();
		for(int rowNum=2; rowNum<=totalRows; rowNum++) {
			HashMap<Object, Object> map = new HashMap();
			for(int col=0; col<totalColumns; col++) {
				map.put(getCellData(col, 1), getCellData(col, rowNum));
			}
			dataList.add(map);
		}
		
		return dataList;
	}
	
	public List<?> returnObjectData() {
		File file = new File((String) (System.getProperty("user.dir") + "\\src\\test\\resources\\"+fileName));
		List<?> dataList = Poiji.fromExcel(file, objectName);
		return dataList;
	}
	
	public Object returnObjectDataForARow(int rowNo){
		File file = new File((String) (System.getProperty("user.dir") + "\\src\\test\\resources\\"+fileName));
		List<Object> dataList = Poiji.fromExcel(file, objectName);
		Object obj = dataList.get(rowNo);
		return obj;
	}
	
	public List<?> getCompleteObjectDataFromSheet() {
		int index = workbook.getSheetIndex(sheetName);
		PoijiOptions options = PoijiOptionsBuilder.settings().sheetIndex(index).build();
		File file = new File((String) (System.getProperty("user.dir") + "\\src\\test\\resources\\"+fileName));
		List<?> dataList = Poiji.fromExcel(file, objectName, options);
		return dataList;
	}
	
	public Object returnObjectDataForARowInSheet(int rowNo){
		File file = new File((String) (System.getProperty("user.dir") + "\\src\\test\\resources\\"+fileName));
		int index = workbook.getSheetIndex(sheetName);
		PoijiOptions options = PoijiOptionsBuilder.settings().sheetIndex(index).build();
		List<Object> dataList = Poiji.fromExcel(file, objectName, options);
		Object obj = dataList.get(rowNo);
		return obj;
	}
}
