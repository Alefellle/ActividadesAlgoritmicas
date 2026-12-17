package nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class RetoFinal {
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) {

	}
	
	public static int pedirnumero()  {
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.println("Quieres jugar 1 es si 2 es no");
				numero = Integer.parseInt(entrada.readLine());
				
				if (numero == 1) {
					valido = true;
					
				}else {
					System.out.println("saliendo del juego");
				}
				
			} catch (IOException e) {
				System.out.println("Error al introducir el numero ");
			}
		}
		
		return numero;
		
	}
	
	public static int pedirpuntos1jugador() {
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.println("Dime los puntos del primer jugador");
				numero = Integer.parseInt(entrada.readLine());
				
				
				if (numero >= 0) {
					valido = true;
					
				}else {
					System.out.println("Este numero tiene que ser mayor que 0 ");
				}
				
			} catch (IOException  e) {
				System.out.println("Error al introducir el numero ");
			}
		}
		
		return numero;
		
		
	}
	public static int pedirpuntos2jugador() {
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				System.out.println("Dime los puntos del segundo jugador");
				numero = Integer.parseInt(entrada.readLine());
				
				
				if (numero >= 0) {
					valido = true;
					
				}else {
					System.out.println("Este numero tiene que ser mayor que 0 ");
				}
				
			} catch (IOException  e) {
				System.out.println("Error al introducir el numero ");
			}
		}
		
		return numero;
		
	}
	/*Reto final: torneo de partidas 
	
	Simula un torneo entre dos jugadores. En cada partida, introduce la puntuación de cada jugador; ambas deben ser enteros no negativos. Gana la partida quien obtenga más puntos; también puede haber empate. 
	
	El programa preguntará después de cada partida si se quiere jugar otra. Al finalizar, mostrará: 
	
	Partidas jugadas, victorias de cada jugador y empates. 
	
	Puntos totales de cada jugador. 
	
	Ganador del torneo según el número de partidas ganadas, o empate si tienen las mismas victorias. 
	
	La mayor diferencia de puntos registrada en una partida. 
	
	Ampliación: indica en qué número de partida se produjo por primera vez esa mayor diferencia. 
	
	Para cada ejercicio, podéis pedir un pequeño conjunto de pruebas: un caso normal, uno límite y uno que intente provocar un error. */

	public static void simularpartido() {
		int puntos1jugador =0;
		int puntos2jugador =0;
		int sets1jugador=0;
		int sets2jugador=0;
		int sets = 0;
		boolean valido = false;
		
		while (!valido) {
			puntos1jugador =pedirpuntos1jugador() ;
			puntos2jugador =pedirpuntos2jugador() ;
			
			if (sets == 0) {
				int puntos1set1jugador = puntos1jugador;
				int puntos1set2jugador = puntos2jugador;
				sets ++;
				if (puntos1set1jugador > puntos1set2jugador) {
					sets1jugador++;
				}else {
					sets2jugador++;
				}
				puntos1jugador =pedirpuntos1jugador() ;
				puntos2jugador =pedirpuntos2jugador() ;
			}
			
			else if (sets == 1 ) {
				int puntos2set1jugador = puntos1jugador;
				int puntos2set2jugador = puntos2jugador;
				sets ++;
				if (puntos2set1jugador > puntos2set2jugador) {
					sets1jugador++;
				}else {
					sets2jugador++;
				}
				puntos1jugador =pedirpuntos1jugador() ;
				puntos2jugador =pedirpuntos2jugador() ;
			}
			
			else if (sets == 2 ) {
				int puntos3set1jugador = puntos1jugador;
				int puntos3set2jugador = puntos2jugador;
				sets ++;
				if (puntos3set1jugador > puntos3set2jugador) {
					sets1jugador++;
				}else {
					sets2jugador++;
				}
				puntos1jugador =pedirpuntos1jugador() ;
				puntos2jugador =pedirpuntos2jugador() ;
			}
			
			
			if (sets <3 ) {
				valido = true;
			}else if (sets == 2 ) {
				int puntos4set1jugador = puntos1jugador;
				int puntos4set2jugador = puntos2jugador;
				sets ++;
				
				
				puntos1jugador =pedirpuntos1jugador() ;
				puntos2jugador =pedirpuntos2jugador() ;
			}else if (sets < 5) {
				puntos1jugador= pedirpuntos1jugador();
				puntos2jugador= pedirpuntos2jugador();
				
			} 
			
		}
		
	}
	
	
	
	
	
	
	
	
	
	

}

