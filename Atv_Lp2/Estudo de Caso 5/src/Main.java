public class Main {
    public static void main(String[] args) {

        Pessoa[] pessoas = {
                new Professor("Cleber", "111", "LPII"),
                new Aluno("Hugo", "222", "2024001"),
                new Aluno("Iasmin", "333", "2024002")
        };

        for (Pessoa p : pessoas) {
            p.exibirDados();
        }
    }
}