public abstract class ItemBiblioteca {
    protected String titulo;
    protected String codigo;
    public ItemBiblioteca(String titulo, String codigo) {
        this.titulo = titulo;
        this.codigo = codigo;
    }
    public abstract void exibirInformacoes();
}