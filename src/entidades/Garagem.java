package entidades;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Garagem {
    private List<Carro> estacionamento; 

    public Garagem() {
        this.estacionamento = new ArrayList<>();
    }

    public void adicionarCarro(Carro c) {
        estacionamento.add(c);
        System.out.println("Carro adicionado à garagem!");
    }

    public void exibirGaragem() {
    	int num = 1;
        if (estacionamento.isEmpty()) {
            System.out.println("O pátio está vazio!");
        } else {
            System.out.println("\n--- CARROS NO PÁTIO ---");
            for (Carro c : estacionamento) {
            	System.out.println(num);
                System.out.println(c);
                num = num + 1;
            }
        }
    }
    
    public void removerModelo(String modelo) {
        Carro carroParaRemover = null;
        for(Carro c : estacionamento) {
            if(c.modelo.equalsIgnoreCase(modelo)) { 
                carroParaRemover = c;
                break; 
            }
        }
        
        if (carroParaRemover != null) {
            estacionamento.remove(carroParaRemover);
            System.out.println("Modelo " + modelo + " removido com sucesso!");
        } else {
            System.out.println("Modelo não encontrado na garagem.");
        }
    }

    public void removerMarca(String marca) {
        Carro carroParaRemover = null;
        
        for(Carro c : estacionamento) {
            if(c.marca.equalsIgnoreCase(marca)) {
                carroParaRemover = c;
                break;
            }
        }
        
        if (carroParaRemover != null) {
            estacionamento.remove(carroParaRemover);
            System.out.println("Carro da marca " + marca + " removido!");
        } else {
            System.out.println("Marca não encontrada.");
        }
    }
    
    public void adicionarCarrosPadrao() {
        // 1. Sedans
        this.adicionarCarro(new Sedan("Toyota", "Corolla", 140000, new Motor(2.0, 177, "Flex"), 470, 50));
        this.adicionarCarro(new Sedan("Honda", "Civic", 150000, new Motor(1.5, 173, "Gasolina"), 519, 56));
        this.adicionarCarro(new Sedan("Chevrolet", "Onix Plus", 90000, new Motor(1.0, 116, "Flex"), 469, 44));

        // 2. SUVs
        this.adicionarCarro(new SUV("Jeep", "Compass", 180000, new Motor(1.3, 185, "Flex"), 5, "Não"));
        this.adicionarCarro(new SUV("Land Rover", "Discovery", 600000, new Motor(3.0, 300, "Diesel"), 7, "Sim"));

        // 3. Esportivos
        this.adicionarCarro(new Esportivo("Porsche", "911 Carrera", 900000, new Motor(3.0, 385, "Gasolina"), 4.2, "Retrátil"));
        this.adicionarCarro(new Esportivo("Ferrari", "F8 Tributo", 3500000, new Motor(3.9, 720, "Gasolina"), 2.9, "Fixo Fibra Carbono"));
        
        System.out.println("--> Sistema inicializado com 7 carros padrão!");
    }
    
    public void salvarEmArquivo() {
        String nomeArquivo = "relatorio_carros.txt";
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeArquivo))) {
            
            writer.write("RELATÓRIO FINAL - CONCESSIONÁRIA\n");
            writer.write("================================\n");
            
            for (Carro c : estacionamento) {
                writer.write(c.toString()); 
                writer.newLine(); 
                writer.newLine(); 
            }
            
            System.out.println("Arquivo '" + nomeArquivo + "' gerado com sucesso!");
            
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }
}