// Arvore.java - Implementação de uma Árvore Binária de Busca em Java
// Uma árvore (tree) é uma estrutura de dados não-linear hierárquica.

public class Arvore {

    // Nó da árvore
    static class No {
        int valor;
        No esquerda;
        No direita;

        No(int valor) {
            this.valor = valor;
            this.esquerda = null;
            this.direita = null;
        }
    }

    private No raiz;

    public Arvore() {
        this.raiz = null;
    }

    // Inserir um valor na árvore
    public void inserir(int valor) {
        raiz = inserirRecursivo(raiz, valor);
    }

    private No inserirRecursivo(No no, int valor) {
        if (no == null) {
            return new No(valor);
        }
        if (valor < no.valor) {
            no.esquerda = inserirRecursivo(no.esquerda, valor);
        } else if (valor > no.valor) {
            no.direita = inserirRecursivo(no.direita, valor);
        }
        // Valores duplicados são ignorados (a árvore não permite duplicatas)
        return no;
    }

    // Buscar um valor na árvore
    public boolean buscar(int valor) {
        return buscarRecursivo(raiz, valor);
    }

    private boolean buscarRecursivo(No no, int valor) {
        if (no == null) {
            return false;
        }
        if (valor == no.valor) {
            return true;
        }
        if (valor < no.valor) {
            return buscarRecursivo(no.esquerda, valor);
        }
        return buscarRecursivo(no.direita, valor);
    }

    // Percurso em ordem (in-order traversal): esquerda, raiz, direita
    public void emOrdem() {
        emOrdemRecursivo(raiz);
        System.out.println();
    }

    private void emOrdemRecursivo(No no) {
        if (no != null) {
            emOrdemRecursivo(no.esquerda);
            System.out.print(no.valor + " ");
            emOrdemRecursivo(no.direita);
        }
    }

    public static void main(String[] args) {
        Arvore arvore = new Arvore();

        // Inserir valores
        arvore.inserir(5);
        arvore.inserir(3);
        arvore.inserir(7);
        arvore.inserir(1);
        arvore.inserir(4);
        arvore.inserir(6);
        arvore.inserir(8);

        // Exibir em ordem (deve imprimir: 1 3 4 5 6 7 8)
        System.out.print("Em ordem: ");
        arvore.emOrdem();

        // Buscar valores
        System.out.println("Buscar 4: " + arvore.buscar(4));
        System.out.println("Buscar 9: " + arvore.buscar(9));
    }
}
