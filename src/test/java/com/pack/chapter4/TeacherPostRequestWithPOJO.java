package com.pack.chapter4;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.FileHandler;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pojos.Student;
import com.pojos.Teacher;
import com.utils.FileNameConstants;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class TeacherPostRequestWithPOJO {
	
	public static final ObjectMapper MAPPER = new ObjectMapper();
	

	public static void main(String[] args) throws Exception {
		
		String teacherPostJsonSchema = FileUtils.readFileToString(new File(FileNameConstants.POST_TEACHER_JSON_SCHEMA),"UTF-8");
		
		Student st1 = new Student(5, "sumit", "sharma", 18, "M");
		Student st2 = new Student(6, "anil", "rawat", 24, "M");
		List<Student> list1 = new ArrayList<Student>();
		list1.add(st1);
		list1.add(st2);
		Teacher tt = new Teacher(214, "ravi", "katyal", 42, "abc@xyz.com", 12, list1);
		
		//serialization
		String requestBody = MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(tt);
		System.out.println(requestBody);
		String endPoint = "/teachers/";
		Response response =
				RestAssured
					.given()
						.contentType(ContentType.JSON)
						.body(requestBody)
						.baseUri("https://97mm2.sse.codesandbox.io")
					.when()
						.post(endPoint)
					.then()
						.assertThat()
						.statusCode(200)
						.body(JsonSchemaValidator.matchesJsonSchema(teacherPostJsonSchema))
						.log().all()
					.extract()
						.response();
		
		
		Teacher obj = MAPPER.readValue(requestBody, Teacher.class);
		
		
		
		
	}
}
