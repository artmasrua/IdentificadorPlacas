public class ListaDinamica<T extends Comparable<T>> {
    private class Nodo {
        T elemento;
        Nodo proximo;

        public Nodo(T elemento) {
            this.elemento = elemento;
            this.proximo = null;
        }
    }

    int nElementos;
    Nodo inicio;
    Nodo fim;

    public ListaDinamica() {
        this.nElementos = 0;
        this.inicio = null;
        this.fim = null;
    }

    public boolean estaVazia() {
        return nElementos == 0;
    }

    public void inserir(T elemento) {
        Nodo no = new Nodo(elemento);
        if (estaVazia()) {
            inicio = no;
            fim = no;
            nElementos++;
        } else {
            Nodo atual = inicio;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = no;
            fim = no;
            nElementos++;
        }
    }

    public boolean buscar(T elemento) {
        Nodo atual = inicio;
        while (atual != null) {
            if (atual.elemento.compareTo(elemento) == 0) {
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }
}
