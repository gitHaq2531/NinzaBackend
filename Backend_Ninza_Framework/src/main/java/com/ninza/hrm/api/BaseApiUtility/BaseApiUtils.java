package com.ninza.hrm.api.BaseApiUtility;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.ninza.hrm.api.GenericUtility.FileUtility;

import java.io.IOException;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseApiUtils 
{
	FileUtility fUtils=new FileUtility();
	public RequestSpecification specReqObj;
	public static ResponseSpecification specRespObj;
@BeforeSuite
public void beforeSuiteExecute() throws IOException
{
	System.out.println("======before suite====");
	System.out.println("report configure");
	System.out.println("===connect to database===");
	
	RequestSpecBuilder builder = new RequestSpecBuilder();
	builder.setContentType(ContentType.JSON);
	builder.setBaseUri(fUtils.getDataFromProperties("BaseURI"));
	specReqObj = builder.build();
	
	ResponseSpecBuilder resBuilder = new ResponseSpecBuilder();
	resBuilder.expectContentType(ContentType.JSON);
	specRespObj = resBuilder.build();
	RestAssured.useRelaxedHTTPSValidation();
	
}
@AfterSuite
public void afterSuiteExecute()
{
	System.out.println("====after suite====");
	System.out.println("report save");
	System.out.println("===close database connection===");
}
}
