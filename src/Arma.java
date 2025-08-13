public class Arma {
    /*Criando uma classe Arma
A classe Arma deve ter os atributos nome e dano.
Crie um método usar() que imprime "A arma foi usada para atacar causando X de dano!", onde X é o dano da arma.
Instancie uma arma e chame o método usar().*/
    String nmArma;
    double dano;

    public String usar(){
        System.out.println("A arma foi usada para atacar causando "+dano+" de dano!");
        return "";
    }
}
