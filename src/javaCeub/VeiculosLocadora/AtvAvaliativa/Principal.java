package javaCeub.VeiculosLocadora.AtvAvaliativa;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        ArrayList<Veiculo> veiculos = new ArrayList<>();

        veiculos.add(new Carro("Toyota", "Corolla", 2020, 150.0, "SGE-3421", 4));
        veiculos.add(new Moto("BMW", "S1000RR", 2024, 100.0, "HIU-7053", 1000));
        veiculos.add(new Caminhao("Volvo", "FH", 2025, 300.0, "AQL-6130", 15.0));


        int dias = 5;

        for (Veiculo v : veiculos) {
            System.out.println("Marca: "+v.getMarca()+ " | Modelo: "+v.getModelo()+ " | Placa: "+ v.getPlaca()+ " | Aluguel por "+ dias + " dias: R$ "+ v.calcularAluguel(dias));
        }
    }
}
