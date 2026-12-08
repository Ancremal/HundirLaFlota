package HundirLaFlota;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Cliente {
	public static void main(String[] args) {
		try(Socket socket= new Socket("localhost", 6666);
				PrintWriter pw=new PrintWriter(socket.getOutputStream());
				BufferedReader br=new BufferedReader(new InputStreamReader(socket.getInputStream()));
				Scanner sc=new Scanner(System.in)){
			
			System.out.println("Conectado. Esperando al rival...");
			
			String inicio= br.readLine();
			System.out.println(inicio);
			
			int idJugador= Integer.parseInt(br.readLine());
			System.out.println("Tu id de la partida es: "+idJugador);
			
			System.out.println("Tus barcos son: Portaaviones (5 casillas), Acorazado (4 casillas),"
					+ " Crucero (3 casillas), Submarino (3 casillas), Destructor (2 casillas)");
			
			
			String tableroincial=br.readLine();
			//ahora lo pinto bonito
			pintarTablero(tableroincial);
			
			String turno=br.readLine(); //esto es el TU TURNO
			while(turno!=null) {
				if(turno.equals("DERROTA")){
					System.out.println("HAs perdido");
					break;
				}
				else if(turno.equals("VICTORIA")) {
					System.out.println("Has ganado");
					break;
				}
				else if (turno.equals("TURNO RIVAL")) {
					System.out.println();
					System.out.println("Esperando que juegue el rival...");
				} 
				else if(turno.equals("TU TURNO")) {
					
					int fila=-1;
					while(fila >9 || fila<0) {
						System.out.println("introduce número de fila (del 0 al 9) para atacar");
						try {
							fila=sc.nextInt();
							sc.nextLine();
							if(fila>9 || fila<0) {
								System.out.println("escribe una fila válida");
							}
						}
						catch( InputMismatchException e) {
							e.printStackTrace();
						}
					}
					
					pw.println(fila);
					pw.flush();
					int columna=-1;
					while(columna >9 || columna<0) {
						System.out.println("introduce número de columa (del 0 al 9) para atacar");
						try {
							columna=sc.nextInt();
							sc.nextLine();
							if(columna>9 || columna<0) {
								System.out.println("escribe una columna válida");
							}
						}
						catch( InputMismatchException e) {
							e.printStackTrace();
						}
					}
					
					
					
					pw.println(columna);
					pw.flush();
					
					
					String respuesta=br.readLine();
					
					//REPETIDA  HUNDIDO FIN DE PARTIDA AGUA TOCADO
					//si es repetida que vueñva al bucle
					
					if(!respuesta.equals("REPETIDA")) {
						System.out.println(respuesta);
						String tablero=br.readLine();
						System.out.println("Tu tablero actualmente: ");
						pintarTablero(tablero);
						String tablerorival=br.readLine();
						System.out.println("Tablero del rival actualmente:");
						
						pintarTablero(tablerorival);
						
						int misBarcos=Integer.parseInt(br.readLine());

						int susBarcos=Integer.parseInt(br.readLine());
						
						System.out.println("Te quedan "+misBarcos+" vivos.");
						System.out.println("A tu rival le quedan "+susBarcos+ " barcos vivos." );
						
						
					}
					if(respuesta.equals("FIN DE PARTIDA")) {
						System.out.println("Se acabó la partida");
					}
					
					
				}
				turno=br.readLine();
				
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	private static void pintarTablero(String tablero) {
		String[] filas=tablero.split("split");
		for (int i=0; i<filas.length; i++) {
			System.out.println(filas[i]);
		}
	}
}
