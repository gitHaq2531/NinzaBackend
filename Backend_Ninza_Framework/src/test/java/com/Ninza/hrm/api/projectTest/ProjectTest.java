package com.Ninza.hrm.api.projectTest;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.ninza.hrm.api.BaseApiUtility.BaseApiUtils;
import com.ninza.hrm.api.GenericUtility.JavaUtils;
import com.ninza.hrm.api.pojoClassUtility.IEndPoints;
import com.ninza.hrm.api.pojoClassUtility.ProjectPojoUtility;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import java.io.IOException;

public class ProjectTest extends BaseApiUtils
{
@Test
public void createProjectTest() throws IOException
{
	JavaUtils jUtils= new JavaUtils();
	String expected_msg ="Successfully Added";
	
	ProjectPojoUtility pojoObj=new ProjectPojoUtility("afzaul", "testYantra_Soft"+jUtils.getRandomValue(), "created", 0);
	Response resp = given()
		.spec(specReqObj)
		.body(pojoObj)
	.when()
		.post(IEndPoints.add_project);
	
	resp.then()
		.assertThat().statusCode(201)
		.assertThat().time(Matchers.lessThan(3000l))
		.spec(specRespObj)
		.log().all();
	
	String msg = resp.jsonPath().get("msg");
	Assert.assertEquals(msg,expected_msg,"msg is not matching");
}
}
