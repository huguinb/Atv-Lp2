public class Main {
    public static void main(String[] args) {

        ItemBiblioteca[] itens = {
                new Livro("Java", "L01", "Cleber", 300),
                new Revista("Info", "R01", 25),
                new DVD("Matrix", "D01", 120)
        };

        for (ItemBiblioteca item : itens) {
            item.exibirInformacoes();
        }
    }
}