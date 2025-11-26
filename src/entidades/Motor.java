package entidades;

public class Motor {
	private double cilindradas;
	private Integer potencia;
	private String tipoCombustivel;
	
	public double getCilindradas() {
		return cilindradas;
	}
	public void setCilindradas(double cilindradas) {
		this.cilindradas = cilindradas;
	}

	public Integer getPotencia() {
		return potencia;
	}

	public void setPotencia(Integer potencia) {
		this.potencia = potencia;
	}

	public String getTipoCombustivel() {
		return tipoCombustivel;
	}

	public void setTipoCombustivel(String tipoCombustivel) {
		this.tipoCombustivel = tipoCombustivel;
	}

	
	
	public Motor(double cilindradas, Integer potencia, String tipoCombustivel) {
		this.cilindradas = cilindradas;
		this.potencia = potencia;
		this.tipoCombustivel = tipoCombustivel;
	}
	
	@Override
	public String toString() {
		return String.format("Cilindradas: %.1fL, Potência: %dcv, Combustível: %s", 
                             cilindradas, potencia, tipoCombustivel);
	}

}




