import java.util.Scanner;

public class MainArvore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArvoreBinaria arvore = new ArvoreBinaria();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Inserir elemento");
            System.out.println("2 - Remover maior elemento");
            System.out.println("3 - Remover menor elemento");
            System.out.println("4 - Remover elemento específico");
            System.out.println("5 - Percurso Pré-Ordem");
            System.out.println("6 - Percurso In-Ordem");
            System.out.println("7 - Percurso Pós-Ordem");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.print("Digite um número para inserir: ");
                int valor = sc.nextInt();
                arvore.inserir(valor);
                System.out.println("Número inserido: " + valor);
            }
            else if (opcao == 2) {
                if (arvore.removerMaior()) {
                    System.out.println("Maior elemento removido.");
                } else {
                    System.out.println("Árvore vazia. Nada a remover.");
                }
            }
            else if (opcao == 3) {
                if (arvore.removerMenor()) {
                    System.out.println("Menor elemento removido.");
                } else {
                    System.out.println("Árvore vazia. Nada a remover.");
                }
            }
            else if (opcao == 4) {
                System.out.print("Digite o valor a ser removido: ");
                int valor = sc.nextInt();
                if (arvore.remover(valor)) {
                    System.out.println("Elemento " + valor + " removido.");
                } else {
                    System.out.println("Elemento " + valor + " não encontrado.");
                }
            }
            else if (opcao == 5) {
                System.out.print("Pré-Ordem: ");
                arvore.preOrdem();
            }
            else if (opcao == 6) {
                System.out.print("In-Ordem: ");
                arvore.inOrdem();
            }
            else if (opcao == 7) {
                System.out.print("Pós-Ordem: ");
                arvore.posOrdem();
            }
            else if (opcao == 0) {
                System.out.println("Saindo...");
            }
            else {
                System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
