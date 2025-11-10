package com.Ninza.hrm.api.projectTest;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import com.ninza.hrm.api.BaseApiUtility.BaseApiUtils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PatchMethod extends BaseApiUtils
{
@Test
public void usePatchMethod()
{
	JSONObject jObj=new JSONObject();
	jObj.put("createdBy", "haque123");
	
	
	given()
		.contentType(ContentType.JSON)
		.body(jObj)
	.when()
		.patch("http://49.249.28.218:8091/project/NH_PROJ_9204")
	.then()
		.assertThat().statusCode(200)
		.log().all();
}
}
