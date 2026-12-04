package HundirLaFlota;

public class Casilla {
	private boolean tocada;
	private Barco barco;
	
	public void ponerBarco(Barco barco) {
		this.barco=barco; 
	}
	
	public boolean tieneBarco() {
		if(this.barco!=null) {
			return true;
		}
		return false;
	}
	
	
	public Barco getBarco() {
		return this.barco;
	}
	public boolean estaTocada() {
		if(this.tocada) {
			return true;
		}
		return false;
	}
	
	public String tocarCasilla() {
		if (this.tocada) {
			return "REPETIDA";
		}
		
		this.tocada = true;
		
		if (this.barco == null) {
			return "AGUA";
		} else {
			this.barco.impactar();
			if (this.barco.estaHundido()) {
				return "HUNDIDO";
			} else {
				return "TOCADO";
			}
		}
	}
		
	
}
