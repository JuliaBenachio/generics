public class SUV extends Carro {

    public SUV(String nome) {
        super(nome);
    }

    @Override
    public void ligar() {
        System.out.println("SUV ligado");
    }
}
