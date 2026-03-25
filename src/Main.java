//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        ListaCarros<Carro> lista = new ListaCarros<>();

        lista.adicionar(new Sedan("Civic"));
        lista.adicionar(new SUV("Jeep Compass"));

        for (Carro carro : lista.getCarros()) {
            System.out.println(carro.getNome());
            carro.ligar();
        }
    }
}