package serialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerialization 
{
public static void main(String[] args) throws IOException, ClassNotFoundException 
{
	FileInputStream fis = new FileInputStream("./file3.txt");
	ObjectInputStream obin=new ObjectInputStream(fis);
	
	Run aData = (Run)obin.readObject();
	System.out.println(aData.age);
	System.out.println(aData.name);
	System.out.println(aData.surNAme);
	System.out.println(aData.id);
}
}
