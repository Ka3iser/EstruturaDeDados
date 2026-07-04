import Pilha.Pilha;
import fila.Fila;
import lista.Lista;

public class Main {
    public static void main(String[] args) {
        //mostraPilha();

        //mostrarFila();

        //mostrarLista();
    }

    private static void mostrarLista(){
        Lista lista = new Lista(5);

        lista.listar("babaca", 0);
        lista.listar(15, 1);
        lista.listar("Henrique", 2);
        lista.listar(17.8, 3);
        lista.listar('a', 4);
        lista.listar("Copa", 6);

        lista.mostrarLista();

        lista.remover("Henrique");

        lista.mostrarLista();

        lista.remover(17.8);

        lista.mostrarLista();

        lista.removerTodos();

        lista.mostrarLista();
    }

    private static void mostrarFila() {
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