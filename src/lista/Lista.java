package lista;

public class Lista {

    private Object lista[];
    private int contador = 0;

    public Lista(int tamanho){
        lista = new Object[tamanho];
    }

    public void listar(Object obj, int index){
        if(!listaCheia() && indiceDisponivel(index)){
            lista[index] = obj;
            contador++;
            System.out.println(String.format("O item %s foi adicionado a lista", obj));
        }else
            System.out.println("A lista está cheia, tire um item da lista para listar um novo item!");

        System.out.println();
    }

    public Object getItem(Object obj){
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] != null && lista[i].equals(obj)){
                return lista[i];
            }
        }
        System.out.println("O elemento não foi encontrado");

        return null;
    }

    public void excluir(int index){
        if (!indiceEmUso(index)) {
            lista[index] = null;
            contador--;
            System.out.println(String.format("O elemento na posição %d foi removido", index));
        }else System.out.println(String.format("O indice %d está vazio ou fora do intervalo da lista!", index));
    }

    public void remover(Object obj){
        if(!listaVazia()){
            for (int i = 0; i < lista.length; i++) {
                if (lista[i] !=null && lista[i].equals(obj)){
                    lista[i] = null;
                    System.out.println(String.format("O item %s foi removido!", obj));
                }
            }
            System.out.println(String.format("O elemento %s não existe na lista", obj));

        }else
            System.out.println("A lsita está vazia, não há itens para retirar da lista!");

        System.out.println();
    }

    public void removerTodos(){
        for (int i = 0; i < lista.length; i++) {
            lista[i] = null;
            contador = 0;
        }
    }

    public void mostrarLista(){
        if (!listaVazia()){
            for (int i = 0; i < lista.length; i++) {
                System.out.print(lista[i] + " | ");
            }
        }
        else
            System.out.println("A lista está vazia, adicione itens a lista antes.");

        System.out.println();
    }

    private boolean listaVazia() {
        return contador == 0;
    }

    private boolean listaCheia() {
        return contador >= lista.length;
    }

    private boolean indiceDisponivel(int index) {
        return indiceValido(index) && lista[index] == null;
    }

    private boolean indiceValido(int index) {
        return index >= 0 && index < lista.length;
    }

    private boolean indiceEmUso(int index){return indiceValido(index) && lista[index] != null;}
}
