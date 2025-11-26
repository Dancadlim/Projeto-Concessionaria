package entidades;

public class SUV extends Carro implements ITributavel {
	private Integer capacidadePassageiros;
	private String tracao4x4;
	
	public Integer getCapacidadePassageiros() {
		return capacidadePassageiros;
	}

	public void setCapacidadePassageiros(Integer capacidadePassageiros) {
		this.capacidadePassageiros = capacidadePassageiros;
	}

	public String getTracao4x4() {
		return tracao4x4;
	}

	public void setTracao4x4(String tracao4x4) {
		this.tracao4x4 = tracao4x4;
	}

	public SUV(String marca, String modelo, double valorVenal, Motor motor, Integer capacidadePassageiros, String tracao4x4) {
		super(marca, modelo, valorVenal, motor);
		this.capacidadePassageiros = capacidadePassageiros;
		this.tracao4x4 = tracao4x4;
	}
	
	@Override
	public double calcularIPVA() {
		return this.valorVenal * 0.04;
	}
	
	@Override
	public String toString() {
	    return super.toString() + 
	           String.format(" | Passageiros: %d | Tração: %s | IPVA (4%%): R$%.2f", 
	                         capacidadePassageiros, tracao4x4, this.calcularIPVA());
	}
	
	
	
	
	
}
