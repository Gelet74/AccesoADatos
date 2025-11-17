package Ejercicios;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import com.google.gson.Gson;

import Pojo.FootballPlayer;

public class FootballlFromJson {

	public static void main(String[] args) {
		
		File archivo = null;
		FileReader reader = null;
		BufferedReader buffer = null;
		String linea,jSonAll = new String();
		Gson gson = new Gson();
		
		try {
			reader = new FileReader("Ficheros\\football.json");
			buffer=new BufferedReader(reader);
			while ((linea=buffer.readLine())!=null) {
				
				jSonAll=jSonAll+linea;
			}
			
			FootballPlayer[]footballPlayers=
					gson.fromJson(jSonAll, FootballPlayer[].class);
			
		for (FootballPlayer fplay:footballPlayers)
		{//System.out.println("NOMBRE JUGADOR: "+fplay.getName());
		System.out.println("TODA INFORMACIÓN DEL JUGADOR: "+ fplay.toString());
			
		}
		}catch(IOException e){
			e.printStackTrace();}
			
		}
		
		
	}


