package com.Ninza.hrm.api.projectTest;

import org.testng.annotations.Test;

import com.ninza.hrm.api.BaseApiUtility.BaseApiUtils;

import static io.restassured.RestAssured.*;

public class GetMethod extends BaseApiUtils
{
@Test
public void useGetMethod()
{
	get("http://49.249.28.218:8091/projects")
	.then()
		.spec(specRespObj)
		.log().all();		
}
}
