package com.Ninza.hrm.api.projectTest;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ninza.hrm.api.BaseApiUtility.BaseApiUtils;
import com.ninza.hrm.api.pojoClassUtility.ProjectPojoUtility;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetConflictTestInProject extends BaseApiUtils
{
	String projectName="";
	ProjectPojoUtility pojoObj;
	@Test
	public void createProjectTest()
	{
		Random rndm=new Random();
		int rndValue = rndm.nextInt(500);
		String expected_msg ="Successfully Added";
		
		pojoObj=new ProjectPojoUtility("afzaul", "testYantra_Soft"+rndValue, "created", 0);
		Response resp = given()
			.contentType(ContentType.JSON)
			.body(pojoObj)
		.when()
			.post("http://49.249.28.218:8091/addProject");
		resp.then()
			.assertThat().statusCode(201)
			.assertThat().time(Matchers.lessThan(3000l))
			.assertThat().contentType(ContentType.JSON)
			.log().all();
		
		String msg = resp.jsonPath().get("msg");
		projectName = resp.jsonPath().get("projectName");
		Assert.assertEquals(msg,expected_msg,"msg is not matching");
	}
	
	@Test(dependsOnMethods = "createProjectTest")
	public void createSameProject()
	{
		Response resp = given()
				.contentType(ContentType.JSON)
				.body(pojoObj)
			.when()
				.post("http://49.249.28.218:8091/addProject");
			resp.then()
				.assertThat().statusCode(409)
				.log().all();
	}
}
