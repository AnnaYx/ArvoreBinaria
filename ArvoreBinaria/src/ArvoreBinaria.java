public class ArvoreBinaria {
    private Node raiz;

    public ArvoreBinaria() {
        raiz = null;
    }

    public boolean estaVazia() {
        return raiz == null;
    }
    public void inserir(int valor) {
        raiz = inserirRec(raiz, valor);
    }

    private Node inserirRec(Node atual, int valor) {
        if (atual == null) {
            return new Node(valor);
        }
        if (valor < atual.getInfo()) {
            atual.setEsquerda(inserirRec(atual.getEsquerda(), valor));
        } else if (valor > atual.getInfo()) {
            atual.setDireita(inserirRec(atual.getDireita(), valor));
        }
        return atual;
    }


    public void preOrdem() {
        preOrdemRec(raiz);
        System.out.println();
    }

    private void preOrdemRec(Node atual) {
        if (atual != null) {
            System.out.print(atual.getInfo() + " ");
            preOrdemRec(atual.getEsquerda());
            preOrdemRec(atual.getDireita());
        }
    }


    public void inOrdem() {
        inOrdemRec(raiz);
        System.out.println();
    }

    private void inOrdemRec(Node atual) {
        if (atual != null) {
            inOrdemRec(atual.getEsquerda());
            System.out.print(atual.getInfo() + " ");
            inOrdemRec(atual.getDireita());
        }
    }
    public void posOrdem() {
        posOrdemRec(raiz);
        System.out.println();
    }

    private void posOrdemRec(Node atual) {
        if (atual != null) {
            posOrdemRec(atual.getEsquerda());
            posOrdemRec(atual.getDireita());
            System.out.print(atual.getInfo() + " ");
        }
    }

    public boolean removerMaior() {
        if (raiz == null) return false;
        raiz = removerMaiorRec(raiz);
        return true;
    }

    private Node removerMaiorRec(Node atual) {
        if (atual.getDireita() == null) {
            return atual.getEsquerda();
        }
        atual.setDireita(removerMaiorRec(atual.getDireita()));
        return atual;
    }


    public boolean removerMenor() {
        if (raiz == null) return false;
        raiz = removerMenorRec(raiz);
        return true;
    }

    private Node removerMenorRec(Node atual) {
        if (atual.getEsquerda() == null) {
            return atual.getDireita();
        }
        atual.setEsquerda(removerMenorRec(atual.getEsquerda()));
        return atual;
    }


    public boolean remover(int valor) {
        if (!existe(valor)) {
            return false;
        }
        raiz = removerRec(raiz, valor);
        return true;
    }
    private Node removerRec(Node atual, int valor) {
        if (atual == null) return null;

        if (valor < atual.getInfo()) {
            atual.setEsquerda(removerRec(atual.getEsquerda(), valor));
        } else if (valor > atual.getInfo()) {
            atual.setDireita(removerRec(atual.getDireita(), valor));
        } else {

            if (atual.getEsquerda() == null) return atual.getDireita();
            if (atual.getDireita() == null) return atual.getEsquerda();

            Node menor = encontrarMenor(atual.getDireita());
            atual.setInfo(menor.getInfo());
            atual.setDireita(removerRec(atual.getDireita(), menor.getInfo()));
        }
        return atual;
    }

    private Node encontrarMenor(Node atual) {
        while (atual.getEsquerda() != null) {
            atual = atual.getEsquerda();
        }
        return atual;
    }


    public boolean existe(int valor) {
        return existeRec(raiz, valor);
    }

    private boolean existeRec(Node atual, int valor) {
        if (atual == null) return false;
        if (valor == atual.getInfo()) return true;
        if (valor < atual.getInfo()) return existeRec(atual.getEsquerda(), valor);
        return existeRec(atual.getDireita(), valor);
    }
}
