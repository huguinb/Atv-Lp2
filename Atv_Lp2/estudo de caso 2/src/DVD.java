public class DVD extends ItemBiblioteca {
    private int duracao;

    public DVD(String titulo, String codigo, int duracao) {
        super(titulo, codigo);
        this.duracao = duracao;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("DVD: " + titulo +
                " Duração: " + duracao + " min");
    }
}