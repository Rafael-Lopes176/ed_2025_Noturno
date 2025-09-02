package javaCeub.VeiculosLocadora.AtvAvaliativa;

class Moto extends Veiculo{
    private int cilindrada;

    public Moto(String marca, String modelo, int ano, double valorDiaria, String placa, int cilindrada) {
        super(marca, modelo, ano, valorDiaria, placa);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public double calcularAluguel(int dias) {
        double valorTotal = getValorDiaria() * dias;
        return valorTotal * 0.95;
    }
}
