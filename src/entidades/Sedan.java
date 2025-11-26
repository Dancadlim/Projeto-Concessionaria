package entidades;

public class Sedan extends Carro implements ITributavel{
	private double tamanhoPortaMalas; 
    private double capacidadeTanque; 
    
    public double getTamanhoPortaMalas() {
        return tamanhoPortaMalas;
    }

    public Sedan(String marca, String modelo, double valorVenal, Motor motor, double tamanhoPortaMalas, double capacidadeTanque) { 
        super(marca, modelo, valorVenal, motor);
        
        this.tamanhoPortaMalas = tamanhoPortaMalas;
        this.capacidadeTanque = capacidadeTanque;
    }
    
    @Override
    public double calcularIPVA() {
        return this.getvalorVenal() * 0.03;
    }
	
    @Override
    public String toString() {
        return super.toString() + 
               String.format(" | Porta Malas: %.1f L | Tanque: %.1f L | IPVA (3%%): R$%.2f", 
                             tamanhoPortaMalas, capacidadeTanque, this.calcularIPVA());
    }
    

}
