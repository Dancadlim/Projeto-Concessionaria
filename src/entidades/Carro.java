package entidades;

public abstract class Carro {
	protected String marca;
	protected String modelo;
	protected double valorVenal;
	private Motor motor;
	
	public Carro(String marca, String modelo, double valorVenal, Motor motor) {
		super();
		this.marca = marca;
		this.modelo = modelo;
		this.valorVenal = valorVenal;
		this.motor = motor;
	}
	
	public double getvalorVenal() {
		return valorVenal;
	}
	
	public Motor getmotor() {
		return motor;
	}
	
	@Override
	public String toString() {
		return "Marca: " + marca + "Modelo: " + modelo + "Motor: " + motor.toString();
	}

}
