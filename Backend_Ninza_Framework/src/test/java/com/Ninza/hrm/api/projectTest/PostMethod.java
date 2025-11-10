package com.Ninza.hrm.api.projectTest;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import com.ninza.hrm.api.BaseApiUtility.BaseApiUtils;
import com.ninza.hrm.api.GenericUtility.FileUtility;
import com.ninza.hrm.api.pojoClassUtility.IEndPoints;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.IOException;

public class PostMethod extends BaseApiUtils
{
@Test
public void usePostMethod() throws IOException
{
	FileUtility fLib=new FileUtility();
	String baseUri = fLib.getDataFromProperties("BaseURI");
	
	JSONObject jObj=new JSONObject();
	jObj.put("createdBy", "haque1");
	jObj.put("status", "created");
	jObj.put("teamSize", 0);
	jObj.put("projectName", "TP1234");
	
	given()
		.spec(specReqObj)
		.body(jObj.toJSONString())
	.when()
		.post(IEndPoints.add_project)
	.then()
		.spec(specRespObj)
		.log().all();
	
}
}
