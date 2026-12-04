package HundirLaFlota;

public class Barco {
	private int longitud;
	private String nombre;
	private int numImpactos;
	
	public Barco(String nombre, int longitud) {
		this.numImpactos=0;
		this.longitud=longitud;
		this.nombre=nombre;
	}
	
	public void impactar() {
		this.numImpactos++;
	}
	
	
	public int getLongitud() {
		return longitud;
	}

	public void setLongitud(int longitud) {
		this.longitud = longitud;
	}

	public char getInicial() {
		return this.getNombre().charAt(0);
	}
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getNumImpactos() {
		return numImpactos;
	}

	public void setNumImpactos(int numImpactos) {
		this.numImpactos = numImpactos;
	}

	public boolean estaHundido() {
		if(this.numImpactos>=this.longitud) {
			return true;
		}
		return false;
	}
	
}
