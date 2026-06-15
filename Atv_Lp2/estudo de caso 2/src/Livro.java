public class Livro extends ItemBiblioteca {
    private String autor;
    private int numeroPaginas;
    public Livro(String titulo, String codigo, String autor, int numeroPaginas) {
        super(titulo, codigo);
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }
    @Override
    public void exibirInformacoes() {
        System.out.println("Livro: " + titulo +
                " Autor: " + autor +
                " Páginas: " + numeroPaginas);
    }
}