package HundirLaFlota;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Servidor {
	public static void main(String[] args) {
		ExecutorService pool= Executors.newCachedThreadPool();
		try(ServerSocket serversocket=new ServerSocket(6666)){
			while(true) {
				Socket socket0=serversocket.accept();
				Socket socket1=serversocket.accept();
				CountDownLatch latch=new CountDownLatch(2); //asi empiezan a la vez 
				Tablero tablero=new Tablero();
				TareaAtenderPeticion tarea0=new TareaAtenderPeticion(socket0, 0, tablero, latch);
				TareaAtenderPeticion tarea1=new TareaAtenderPeticion(socket1, 1, tablero, latch);
				
				pool.execute(tarea0);
				pool.execute(tarea1);
				
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
