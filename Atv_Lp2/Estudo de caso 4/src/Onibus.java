public class Onibus extends Transporte {
    private String linha;

    public Onibus(int capacidade, String linha) {
        super(capacidade);
        this.linha = linha;
    }

    @Override
    public void mostrarDetalhes() {
        System.out.println("Ônibus - Linha: " + linha);
    }
}