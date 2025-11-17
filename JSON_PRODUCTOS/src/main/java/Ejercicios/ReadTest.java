package Ejercicios;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadTest {

	public static void main(String[] args) {
		
	JSONParser parse= new JSONParser();	
	JSONArray jArray=null;
	
	try {
		Object obj=parse.parse(new FileReader("Ficheros\\test.json"));
		JSONObject jObj = (JSONObject)obj;
		System.out.println(jObj.get("name"));
		
		jArray=(JSONArray) jObj.get("messages");
		for(Object cad:jArray) {
			System.out.println("Mensaje: "+cad.toString());
		}
		
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (ParseException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}	

	}

}
