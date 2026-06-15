public class Bicicleta extends Transporte {
    private boolean temMarchas;

    public Bicicleta(int capacidade, boolean temMarchas) {
        super(capacidade);
        this.temMarchas = temMarchas;
    }

    @Override
    public void mostrarDetalhes() {
        System.out.println("Bicicleta - Marchas: " + temMarchas);
    }
}