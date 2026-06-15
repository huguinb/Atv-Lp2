public class Main {
    public static void main(String[] args) {

        Transporte[] frota = {
                new Bicicleta(1, true),
                new Carro(5, "Gasolina"),
                new Onibus(40, "101")
        };

        for (Transporte t : frota) {
            t.mostrarDetalhes();
        }
    }
}