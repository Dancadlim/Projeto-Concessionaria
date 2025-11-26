package entidades;

public class Esportivo extends Carro implements ITributavel {
	private double de0a100;
	private String tipoAerofolio;
	
	public double getDe0a100() {
		return de0a100;
	}

	public void setDe0a100(double de0a100) {
		this.de0a100 = de0a100;
	}

	public String getTipoAerofolio() {
		return tipoAerofolio;
	}

	public void setTipoAerofolio(String tipoAerofolio) {
		this.tipoAerofolio = tipoAerofolio;
	}

	public Esportivo(String marca, String modelo, double valorVenal, Motor motor, double de0a100, String tipoAerofolio) {
		super(marca, modelo, valorVenal, motor);
		this.de0a100 = de0a100;
		this.tipoAerofolio = tipoAerofolio;
	}
	
	@Override
	public double calcularIPVA() {
		return this.getvalorVenal() * 0.07;
	}
	
	@Override
	public String toString() {
	    return super.toString() + 
	           String.format(" | 0 a 100km/h: %.1fs | Aerofólio: %s | IPVA (7%%): R$%.2f", 
	                         de0a100, tipoAerofolio, this.calcularIPVA());
	}
	
	

}
