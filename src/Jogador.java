public class Jogador {
    /*Criando uma classe Jogador
Crie uma classe Jogador com os atributos nome, pontuacao e nivel.
Crie um método subirDeNivel() que aumenta o nível do jogador e imprime "O jogador subiu de nível!".
Instancie dois jogadores e faça um deles subir de nível.*/
    String nmjogador;
    double pontuação;
    int nljogador;

    public int subirDeNivel( ){
       nljogador++;
        System.out.println("O jogador subiu de nivel! \nNivel:"+nljogador);

        return 0;
    }
}
