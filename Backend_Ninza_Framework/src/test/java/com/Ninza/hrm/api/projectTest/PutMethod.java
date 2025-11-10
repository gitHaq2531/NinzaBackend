package com.Ninza.hrm.api.projectTest;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import com.ninza.hrm.api.BaseApiUtility.BaseApiUtils;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PutMethod extends BaseApiUtils
{
@Test
public void usePutMethod()
{
	JSONObject jObj=new JSONObject();
	jObj.put("createdBy", "haque1");
	jObj.put("status", "created");
	jObj.put("teamSize", 0);
	
	given()
		.contentType(ContentType.JSON)
		.body(jObj)
	.when()
		.put("http://49.249.28.218:8091/project/NH_PROJ_18040")
	.then()
		.log().all()
		.assertThat().statusCode(200);
}
}
