import java.util.Scanner;

public class Main {

    public static int MercadoDoAndrey(int[] quantidades) {
        int contador = 0;
        for (int quantidade : quantidades) {
            if (quantidade < 10) {
                contador++;
            }
        }
        return contador; 
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] frutas = new String[3];
        int[] estoques = new int[3];
        System.out.println("Bem vindo ao mercado do  Andrey ");
        // bom esse aqui é entrada de dados do nosso mercado do Andrey
        for (int i = 0; i < 3; i++) {
            System.out.print("Digite o nome da fruta que deseja " + (i + 1) + ": ");
            frutas[i] = scanner.nextLine();
//aqui serve para quantidade de frutas no estoque
            System.out.print("Digite a quantidade em estoque  de " + frutas[i] + ": ");
            estoques[i] = scanner.nextInt();
            scanner.nextLine(); // serve para limpar
        }
// fruta em estoque do mercado do senhor Andrey
        System.out.println("\nFrutas com estoque baixo:");

        for (int i = 0; i < 3; i++) {
            if (estoques[i] < 10) {
                System.out.println(frutas[i] + " - " + estoques[i] + " unidades");
            }
        }

        // serve para contarrrrrrrrr
        int totalBaixo = MercadoDoAndrey(estoques);
        System.out.println("\nTotal de frutas com estoque baixo: " + totalBaixo);

        scanner.close();
    }
}
