public class Sedan extends Carro {

    public Sedan(String nome) {
        super(nome);
    }

    @Override
    public void ligar() {
        System.out.println("Sedan ligado");
    }
}