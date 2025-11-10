package jacksonSerialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

class JAcksonSr
{
	private String name;
	private String id;
	private int age;
	
	public JAcksonSr() {}
	
	public JAcksonSr(String name, String id, int age) {
		super();
		this.name = name;
		this.id = id;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
}

public class JK_Serialization 
{
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException 
	{
		JAcksonSr jObj=new JAcksonSr("haque", "haq12345", 25);
		ObjectMapper objM=new ObjectMapper();
		objM.writeValue(new File("./jsonFile.json"), jObj);
		System.out.println("done");
		
	}
}
