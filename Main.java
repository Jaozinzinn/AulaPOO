public class Main {

    public static void main(String[] args) {

        Personagem margarida = new Personagem();

        margarida.nome = "Margarida";
        margarida.energia = 100;
        margarida.elemento = "Natureza";

        margarida.atacar();

        margarida.receberDano(20);

    }

}