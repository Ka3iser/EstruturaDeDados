package fila;

public class Fila {
    private Object fila[];
    private int contador = 0;

    public Fila(int tamanho){
        fila = new Object[tamanho];
    }

    public void enfileirar(Object obj){
        if(!filaCheia()) {
            fila[contador] = obj;
            contador++;
            System.out.println(String.format("O elemento %s foi adicionado", obj));
        }
        else
            System.out.println("A fila está cheia, tire um elemento para enfileiralo");

        System.out.println();
    }

    public void desenfileirar(){
        if(!filaVazia()) {
            System.out.println(String.format("O elemento %s foi retirado da fila", fila[0]));
            fila[0] = null;
            contador--;
        } else{
            System.out.println("A fila está vazia");
        }
        System.out.println();
        organizarFila();
    }

    public void mostrarFila() {
        if(!filaVazia()) {
            for (int i = 0; i < contador; i++) {
                System.out.print(fila[i] + " | ");
            }
        } else{
            System.out.println("A fila está vazia");
        }
        System.out.println();
    }

    public void organizarFila(){
        for (int i = 0; i < contador; i++) {
            fila[i] = fila[i + 1];
        }
    }

    private boolean filaVazia() {
        return contador == 0;
    }

    private boolean filaCheia() {
        return contador == fila.length;
    }
}
