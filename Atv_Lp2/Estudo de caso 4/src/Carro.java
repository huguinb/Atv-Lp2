public class Carro extends Transporte {
    private String combustivel;

    public Carro(int capacidade, String combustivel) {
        super(capacidade);
        this.combustivel = combustivel;
    }

    @Override
    public void mostrarDetalhes() {
        System.out.println("Carro - Combustível: " + combustivel);
    }
}