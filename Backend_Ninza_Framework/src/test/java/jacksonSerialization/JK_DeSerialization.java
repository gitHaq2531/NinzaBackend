package jacksonSerialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JK_DeSerialization 
{
	public static void main(String[] args) throws StreamReadException, DatabindException, IOException 
	{
		ObjectMapper objMp=new ObjectMapper();
		JAcksonSr value = objMp.readValue(new File("./jsonFile.json"), JAcksonSr.class);
		System.out.println(value.getName());
		System.out.println(value.getAge());
		System.out.println(value.getId());

		
	}
}
