import Pilha.Pilha;

public class Main {
    public static void main(String[] args) {
        Pilha pilha = new Pilha(5);

        pilha.empilhar(5);
        pilha.empilhar("Olá");
        pilha.empilhar(17.8);
        pilha.empilhar(true);
        pilha.empilhar("Brasil");
        pilha.empilhar("Brasil");

        pilha.quantidadeElementos();
        pilha.mostrarPilha();
        pilha.desempilhar();

        pilha.mostrarPilha();

        pilha.desempilhar();
        pilha.desempilhar();
        pilha.desempilhar();
        pilha.desempilhar();
        pilha.desempilhar();


    }
}