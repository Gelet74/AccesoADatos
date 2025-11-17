package Ejercicios;

import java.util.Arrays;
import java.util.List;

import Pojo.FootballPlayer;

public class FootballToJson {

	public static void main(String[] args) {
	
		List<FootballPlayer>ValenciaTeam=Arrays.asList(
				new FootballPlayer(13, 
						"Cañizares", Arrays.asList("portero"), 
						"Valencia CF"),
				new FootballPlayer(7,
						"Villa", Arrays.asList("delantero"), "Valencia CF"));

	}

}
