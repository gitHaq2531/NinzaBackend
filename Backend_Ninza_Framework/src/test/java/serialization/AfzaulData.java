package serialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Run implements Serializable
{
	String name;
	String surNAme;
	String id;
	int age;
	public Run(String name, String surNAme, String id, int age) {
		super();
		this.name = name;
		this.surNAme = surNAme;
		this.id = id;
		this.age = age;
	}
}

public class AfzaulData
{
	public static void main(String[] args) throws IOException 
	{
		Run slObj=new Run("afz", "haq", "haq123", 26);
		FileOutputStream fos=new FileOutputStream("./file3.txt");
		ObjectOutputStream obos=new ObjectOutputStream(fos);
		obos.writeObject(slObj);
	}
}
