package aplicacao;

import java.util.Scanner;
import entidades.*;

public class Executavel {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Garagem patio = new Garagem();
        patio.adicionarCarrosPadrao();
        
        System.out.println("Bem vindo ao sistema da Concessionaria BBID");
        boolean flag = true;
        
        while (flag){
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Adicionar Carros");
            System.out.println("2 - Remover Carros");
            System.out.println("3 - Ver lista de carros");
            System.out.println("4 - Sair");
            System.out.print("Opção: ");
            
            int escolha = sc.nextInt();
            sc.nextLine();
            String sn = null;
            
            switch(escolha) {
                case 1:
                    System.out.println("\n--- Adicionar Carro ---");
                    System.out.print("Cilindradas: ");
                    double cilindradas = sc.nextDouble();
                    System.out.print("Potência: ");
                    Integer pot = sc.nextInt();
                    System.out.print("Combustível: ");
                    String tipoComb = sc.next(); 
                    sc.nextLine();
                    Motor motor = new Motor(cilindradas, pot, tipoComb);
                
                    System.out.print("Marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Modelo: ");
                    String mod = sc.nextLine();
                    System.out.print("Valor Venal: ");
                    double VV = sc.nextDouble();
                    sc.nextLine();
                
                    System.out.println("Tipo: (1) Sedan | (2) Esportivo | (3) SUV");
                    int tipoCarro = sc.nextInt();
                    sc.nextLine();
                    
                    switch (tipoCarro) {
                        case 1:
                            System.out.print("Porta Malas: ");
                            double portaMalas = sc.nextDouble();
                            System.out.print("Tanque: ");
                            double tanque = sc.nextDouble();
                            Sedan s = new Sedan(marca, mod, VV, motor, portaMalas, tanque);
                            System.out.println(s);
                            
                            System.out.print("Salvar? (s/n): ");
                            sn = sc.next();
                            if (sn.equalsIgnoreCase("s")){ 
                                patio.adicionarCarro(s);
                            }
                            break;
                            
                        case 2:
                            System.out.print("0 a 100: ");
                            double zeroCem = sc.nextDouble();
                            sc.nextLine(); 
                            System.out.print("Aerofólio: ");
                            String aero = sc.nextLine();
                            Esportivo e = new Esportivo(marca, mod, VV, motor, zeroCem, aero);
                            System.out.println(e);
                            
                            System.out.print("Salvar? (s/n): ");
                            sn = sc.next();
                            if (sn.equalsIgnoreCase("s")){
                                patio.adicionarCarro(e);
                            }
                            break;
                            
                        case 3:
                            System.out.print("Passageiros: ");
                            Integer pass = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Tração 4x4: ");
                            String tracao = sc.nextLine();
                            SUV su = new SUV(marca, mod, VV, motor, pass, tracao);
                            System.out.println(su);
                            
                            System.out.print("Salvar? (s/n): ");
                            sn = sc.next();
                            if (sn.equalsIgnoreCase("s")){
                                patio.adicionarCarro(su);
                            }
                            break; 
                    }
                    break;
                
                case 2:
                    System.out.println("\n--- Remover Carro ---");
                    System.out.println("Procurar por: (1) Modelo | (2) Marca");
                    int tipoRemover = sc.nextInt();
                    sc.nextLine();
                    
                    switch(tipoRemover) {
                        case 1:
                            System.out.print("Digite o Modelo: ");
                            patio.exibirGaragem();
                            String mode = sc.nextLine();
                            patio.removerModelo(mode);
                            break; 
                        case 2:
                            System.out.print("Digite a Marca: ");
                            patio.exibirGaragem();
                            String marc = sc.nextLine();
                            patio.removerMarca(marc);
                            break; 
                    }
                    break; 

                case 3:
                    System.out.println("\n--- Lista de Carros ---");
                    patio.exibirGaragem();
                    break;
                    
                case 4:
                	System.out.println("Gerando impressão com os carros");
                	patio.salvarEmArquivo();
                    flag = false;
                    System.out.println("Encerrando programa.");
                    break;
                case 5:
                	System.out.println("Opção Alterar escolhida");
                	System.out.println("Escolha o indice do carro que deseja alterar entre os carros abaixo: ");
                	

                default:
                    System.out.println("Opção inválida!");
            }
        }
        
        sc.close();
    }
}