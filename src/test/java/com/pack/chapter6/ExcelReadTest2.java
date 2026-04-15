package com.pack.chapter6;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.utils.ReadExcel;



public class ExcelReadTest2 {

	public static void main(String[] args) throws IOException {
		ReadExcel util = new ReadExcel("PostData.xlsx", "postdata");
		System.out.println(util.getRowCount()+"******************"+util.getColumnCount());
//		System.out.println(util.getCellData(0, 1));
//		Map<Object, Object> map = util.getRowDataInMap(4);
//		System.out.println(util.getRowDataInMap(2));
//		for(Map.Entry<Object, Object> entry : map.entrySet()) {
//			System.out.println(entry.getKey()+"************************"+entry.getValue());
//		}
		
		List<HashMap<Object,Object>> dl = util.getAllRowListInMap();
		for(int count =0; count<dl.size(); count++) {
			HashMap<Object,Object> map = dl.get(count);
			for(Map.Entry<Object, Object> entry : map.entrySet()) {
				System.out.println(entry.getKey()+"************************"+entry.getValue());
			}
			System.out.println("*******************************************");
		}
	}
}
