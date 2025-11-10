package com.ninza.hrm.api.GenericUtility;

import org.hamcrest.Matchers;
import io.restassured.response.Response;

public class RestAssuredUtility 
{

	public void verifyResponseTime(Response resp,long time){
		resp.then().assertThat().time(Matchers.lessThan(time));
	}
	
	public void verifyResponseBody(Response resp,String key,String value){
		resp.then().assertThat().header(key, value);
	}
	
	public void verifyStatusLine(Response resp,String satatusLine){
		resp.then().assertThat().statusLine(satatusLine);
	}
	
	public void verifyStatusCode(Response resp,int code){
		resp.then().assertThat().statusCode(code);
	}
	
	public void verifyBothResponseTime(Response resp,long minTime, long maxTime) {
		resp.then().assertThat().time(Matchers.both(Matchers.lessThan(maxTime)).and(Matchers.greaterThan(minTime)));
	}
}
