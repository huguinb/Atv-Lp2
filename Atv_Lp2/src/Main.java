public class Main {
    public static void main(String[] args) {

        Funcionario[] funcionarios = {
                new FuncionarioHorista("Hugo", "123", 40, 25),
                new FuncionarioMensalista("Matheus", "456", 3000),
                new FuncionarioHorista("Iasmin", "890", 20, 30)
        };

        for (Funcionario f : funcionarios) {
            System.out.println("Pagamento: R$ " + f.calcularPagamento());
        }
    }
}