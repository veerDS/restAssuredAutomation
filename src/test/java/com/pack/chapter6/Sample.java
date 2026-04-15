package com.pack.chapter6;

import org.json.simple.JSONArray;

import com.pojos.TokenClass;

public class Sample {

	public static void main(String[] args) {
		TokenClass tc = new TokenClass();
		tc.setToken("1234");
		System.out.println(tc);
		System.out.println(tc.getToken());
		
		JSONArray js=null;
		
	}
}
