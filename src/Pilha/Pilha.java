package Pilha;

public class Pilha {

    private Object[] pilha;
    private int topoDaPilha = 0;

    public Pilha(int capacidadeMaxima){
        pilha = new Object[capacidadeMaxima];
    }

    public void empilhar(Object obj){
        if (!lotado()){
            pilha[topoDaPilha] = obj;
            topoDaPilha++;
            System.out.println(String.format("O elemento %s foi adicionado", obj));
        }
        else {
            System.out.println("A pilha está cheia, para adicionar um novo elemento, desempilhe um elemento da pilha");
        }
    }

    public void desempilhar(){
        if (!pilhaVazia()) {
            topoDaPilha--;
            System.out.println(String.format("O elemento %s foi desempilhado", pilha[topoDaPilha]));
            pilha[topoDaPilha] = null;

        }
        else {
            System.out.println("A pilha está vazia, adicone um elemento para desempilhar");
        }
    }

    public void mostrarPilha(){
        for (int i = 0; i < topoDaPilha; i++) {
            System.out.print(pilha[i] + " | ");
        }

        System.out.println();
    }

    public int quantidadeElementos(){
        System.out.println(String.format("A pilha tem %d elemento(s).", topoDaPilha));
        return topoDaPilha;
    }

    private boolean pilhaVazia() {
        return topoDaPilha == 0;
    }

    private boolean lotado() {
        return topoDaPilha == pilha.length;
    }
}
