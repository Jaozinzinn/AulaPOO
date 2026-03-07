public class Personagem {

    String nome;
    int energia;
    String elemento;

    void atacar() {
        System.out.println(nome + " atacou com o elemento " + elemento + "!");
    }

    void receberDano(int dano) {
        energia = energia - dano;
        System.out.println(nome + " recebeu " + dano + " de dano!");
        System.out.println("Energia restante: " + energia);
    }

}