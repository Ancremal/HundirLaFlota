package HundirLaFlota;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;

public class TareaAtenderPeticion implements Runnable {
	private Socket s;
	private int idJugador;
	private Tablero tablero;
	private CountDownLatch latch;
	
	public TareaAtenderPeticion(Socket s, int idJugador, Tablero tablero, CountDownLatch latch) {
		
		this.s = s;
		this.idJugador = idJugador;
		this.tablero = tablero;
		this.latch=latch;
	}

	@Override
	public void run() {
		this.latch.countDown();
		
		try(Socket socket=this.s;
				PrintWriter pw=new PrintWriter(socket.getOutputStream(),true);
				BufferedReader br=new BufferedReader(new InputStreamReader(socket.getInputStream()))){
			this.latch.await();
			pw.flush();
			
			int idRival=0;
			if(this.idJugador==0) {
				idRival=1;
			}
			
			pw.println("COMENZANDO LA PARTIDA");
			pw.flush();
			pw.println(this.idJugador);
			pw.flush();
			pw.println(this.tablero.getTableroPintado(idJugador));
			
			while(!this.tablero.esFinPartida()) {
				
				if (!this.tablero.esTurnoJugador(idJugador) && !this.tablero.esFinPartida()) {
					pw.println("TURNO RIVAL");
					while (!this.tablero.esTurnoJugador(idJugador) && !this.tablero.esFinPartida()) {
						Thread.sleep(3000); //para que no se esté llenado el socket de mensajes, se para 3 segundos en lo que el contricante ataca
					}
				}
				
				if(this.tablero.esFinPartida()) {
					break; //si el rival ha ganado ya
				}
				
				
				String respuesta = "REPETIDA";
				while (respuesta.equals("REPETIDA")) {
					pw.println("TU TURNO");
					int fila = Integer.parseInt(br.readLine());
					int col = Integer.parseInt(br.readLine());

					respuesta = this.tablero.atacar(fila, col, this.idJugador);
					pw.println(respuesta);
				}
				
				pw.println(this.tablero.getTableroPintado(this.idJugador));
				pw.println(this.tablero.getTableroRivalPintado(idRival));
				pw.println(this.tablero.getBarcosVivos(this.idJugador)); //los suyos
				pw.println(this.tablero.getBarcosVivos(idRival)); //los del rival
				
				
				
				
				
			}
			
			if(this.tablero.getBarcosVivos(idJugador)==0) {
				pw.println("DERROTA");
			}
			else {
				pw.println("VICTORIA");
			}
			
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	
}
