import Pilha.Pilha;
import fila.Fila;

public class Main {
    public static void main(String[] args) {
        //mostraPilha();

        Fila fila = new Fila(5);

        fila.enfileirar("Brasil");
        fila.enfileirar("vai");
        fila.enfileirar("ganhar");

        fila.mostrarFila();

        fila.desenfileirar();

        fila.mostrarFila();

        fila.desenfileirar();

        fila.mostrarFila();

        fila.enfileirar(15);
        fila.enfileirar("copas");
        fila.enfileirar("confia");

        fila.mostrarFila();
    }

    private static void mostraPilha() {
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