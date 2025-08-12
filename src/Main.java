import java.util.Scanner;

public class Main {

    public static int estoquedojao(int[] quantidades) {
        int contador = 0;
        for (int quantidade : quantidades) {
            if (quantidade < 10) {
                contador++;
            }
        }
        return contador; // serve para devolver,pesquisei no chat, oque eu entendi que return serve para retornar um valor de dentro do metodo.
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] frutas = new String[3];
        int[] estoques = new int[3];
        System.out.println("Bem vindo ao mercado do  jaozinho ");
        // bom esse aqui é entrada de dados do nosso mercado do joooaoooo
        for (int i = 0; i < 3; i++) {
            System.out.print("Digite o nome da fruta que deseja " + (i + 1) + ": ");
            frutas[i] = scanner.nextLine();
//aqui serve para quantidade de fruntas no estoque
            System.out.print("Digite a quantidade em estoque  de " + frutas[i] + ": ");
            estoques[i] = scanner.nextInt();
            scanner.nextLine(); // serve para limpar
        }
// frunta em estoque do mercado do senhor jaoooozinhoo
        System.out.println("\nFrutas com estoque baixo:");

        for (int i = 0; i < 3; i++) {
            if (estoques[i] < 10) {
                System.out.println(frutas[i] + " - " + estoques[i] + " unidades");
            }
        }

        // serve para contarrrrrrrrr
        int totalBaixo = estoquedojao(estoques);
        System.out.println("\nTotal de frutas com estoque baixo: " + totalBaixo);

        scanner.close();
    }
}
