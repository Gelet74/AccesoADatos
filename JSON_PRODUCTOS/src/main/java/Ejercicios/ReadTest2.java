package Ejercicios;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadTest2 {

	public static void main(String[] args) {
	
		JSONParser parse = new JSONParser();
		JSONArray jArray,jArray2 = null;
		JSONObject jObject,jObject2= null;
		
		
		try {
			Object docobj = parse.parse(new FileReader("Ficheros\\test2.json"));
			JSONObject jObj = (JSONObject) docobj;
			jArray = (JSONArray) jObj.get("pages");
			for (Object obj:jArray) {
				jObject=(JSONObject) obj;
				System.out.println("Páginas URL: "+jObject.get("pageUrl"));
				jArray2=(JSONArray)jObject.get("results");
				for (Object obj2:jArray2) {
					jObject2=(JSONObject) obj2;
					System.out.println("Números: "+jObject2.get("number"));
				}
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
