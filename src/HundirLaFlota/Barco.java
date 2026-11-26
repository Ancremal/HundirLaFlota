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
	
	public boolean estaHundido() {
		if(this.numImpactos>=this.longitud) {
			return true;
		}
		return false;
	}
	
}
