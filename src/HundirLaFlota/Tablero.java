package HundirLaFlota;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Tablero {
	private static final int tamaniotablero=10;
	private Casilla[][] tableroJ0;
	private Casilla[][] tableroJ1;

	private List<Barco> flotaJ0;
	private List<Barco> flotaJ1;

	
	private int barcosVivosJ0;
	private int barcosVivosJ1;
	private int turnoActual;
	private boolean finPartida;
	
	
	public Tablero() {
		this.finPartida=false;
		this.turnoActual=0; 
		
		this.tableroJ0=new Casilla[tamaniotablero][tamaniotablero];
		this.tableroJ1=new Casilla[tamaniotablero][tamaniotablero];
		
		this.flotaJ0=new ArrayList<Barco>();
		this.flotaJ1=new ArrayList<Barco>();
		
		for (int f=0; f<tamaniotablero; f++) {
			for (int c=0; c<tamaniotablero; c++) {
				this.tableroJ0[f][c]=new Casilla();

				this.tableroJ1[f][c]=new Casilla();
			}
		}
		
		this.colocarBarcos(flotaJ0, tableroJ0);
		this.colocarBarcos(flotaJ1, tableroJ1);
		//this.flotaJ0=colocarbarcos();
		this.barcosVivosJ0=5;
		this.barcosVivosJ1=5;
	}
	
	
	public  void colocarBarcos(List<Barco> barcos, Casilla[][] tablero) {
		Random rand=new Random();
		String[] nombresBarco= {"Portaaviones", "Acorazado", "Crucero", "Submarino", "Destructor "};
		int[] medidas= {5, 4,3,3,2};
		
		for (int i = 0; i < nombresBarco.length; i++) {
			
			Barco b = new Barco(nombresBarco[i], medidas[i]);
			boolean colocado = false;

			while (!colocado) {
				int f = rand.nextInt(tamaniotablero); //fila
				int c = rand.nextInt(tamaniotablero); //columna
				boolean horizontal = rand.nextBoolean(); //para que se ponga en horizontal o vertical

				if (cabeBarco(tablero, f, c, medidas[i], horizontal)) { 
					for (int k = 0; k < medidas[i]; k++) {
						if (horizontal) {
							tablero[f][c + k].ponerBarco(b);
						} else {
							tablero[f + k][c].ponerBarco(b);
						}
					}
					barcos.add(b);
					colocado = true;
				}
			}
		}
		
		
	}


	private boolean cabeBarco(Casilla[][] tablero, int f, int c, int medidas, boolean horizontal) {
		if(horizontal && c+medidas > tamaniotablero ) { //se sale por al derecha
			return false;
		}
		if(!horizontal && f+medidas > tamaniotablero) {
			return false; //Se sale por abajo
		}
		
		for (int i=0; i<medidas; i++){
			if(horizontal) {
				if(tablero[f][c+i].tieneBarco()) {
					return false;
				}
			}
			else {
				if(tablero[f+i][c].tieneBarco()) {
					return false;
				}
			}
		}
		return true;
		
		// TODO Auto-generated method stub
		
	}
	
	public synchronized boolean esFinPartida() {
		return this.finPartida;
	}
	
	public synchronized boolean esTurnoJugador(int idJugador) {
		return (this.turnoActual==idJugador);
	}
	
	
	public synchronized int getBarcosVivos(int idJugador) {
		if(idJugador==0) {
			return this.barcosVivosJ0;
		}
		return this.barcosVivosJ1;
	}
	
	
	public synchronized String atacar(int f, int c, int idJugador) {
		Casilla[][] tableroatacar;
		List<Barco> flotaAtacar;
		
		if(idJugador==0) {
			tableroatacar=this.tableroJ1;
			flotaAtacar=this.flotaJ1;
			
		}
		else{
			tableroatacar=this.tableroJ0;
			flotaAtacar=this.flotaJ0;
			
		}
		
		String respuesta=tableroatacar[f][c].tocarCasilla();
		// REPETIDA AGUA HUNDIDO TOCADO.
		int barcosVivos;
		if (respuesta.equals("REPETIDA")) {
			return "REPETIDA";
		}
		if(respuesta.equals("HUNDIDO")) {
			if(idJugador==1) {
				this.barcosVivosJ0--;
				barcosVivos=this.barcosVivosJ0;
			}
			else {
				this.barcosVivosJ1--;
				barcosVivos=this.barcosVivosJ1;
			}
			if(barcosVivos==0) {
				this.finPartida=true;
				return "FIN DE PARTIDA";
			}
		}
		

		if (idJugador == 0) {
			this.turnoActual = 1;
		} else {
			this.turnoActual = 0;
		}
		return respuesta;
	}
	
	public synchronized String getTableroPintado(int idJugador) {
		//igual le meto que pinte tambien si le han tocado y ha salidon agua
		//luego el cleinte que coja el String, haga un split con la palabra "split" y ya lo pinto bonito allí
		Casilla[][] tableroPintar;
		if(idJugador==0) {
			tableroPintar=this.tableroJ0;
		}
		else {
			tableroPintar=this.tableroJ1;
		}
		String respuesta="tablero de jugador: "+idJugador+": "+"split";
		Casilla casilla;
		char inicial;
		for(int f=0; f<tamaniotablero; f++) {
			respuesta+="FIla "+f+" : ";
			for(int c=0; c<tamaniotablero; c++) {
				casilla=tableroPintar[f][c];
				if(casilla.estaTocada()) {
					respuesta+=" [X] ";
				}
				else {
					if(casilla.tieneBarco()) {
						inicial=casilla.getBarco().getInicial();
						respuesta+=" ["+inicial+"] ";
					}
					else {
						respuesta+= " [ ] ";
					}
				}
			}
			respuesta+= "split";
		}
		return respuesta; 
	}
	
	
	public synchronized String getTableroRivalPintado(int idJugador) {
		Casilla[][] tableroPintar;
		if(idJugador==0) {
			tableroPintar=this.tableroJ1;
		}
		else {
			tableroPintar=this.tableroJ0;
		}
		String respuesta="tablero de jugador: "+idJugador+": "+"split";
		Casilla casilla;
		char inicial;
		for(int f=0; f<tamaniotablero; f++) {
			respuesta+="FIla "+f+" : ";
			for(int c=0; c<tamaniotablero; c++) {
				casilla=tableroPintar[f][c];
				if(casilla.estaTocada()) {
					respuesta+=" [X] ";
				}
				else {
					respuesta+= " [ ] ";
				}
				
			}
			respuesta+= "split";
		}
		return respuesta; 
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
