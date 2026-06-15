public class Main {
    public static void main(String[] args) {

        Animal[] animais = {
                new Cachorro("Rex", 3, "Pastor"),
                new Gato("Jade", 2, "Curta"),
                new Ave("Loro", 1, "Papagaio")
        };

        for (Animal animal : animais) {
            animal.emitirSom();
        }
    }
}