import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    /*conjuntura de collatz
       1-escolha um numero inteiro que possa ser dividido por n
       2-se onumero for par,divida-o por 2
       3-se o numero for impar multiplique por 3 e adcione 1,
       4-repita o processo com o novo valor obtido
       independente do numero inicial escolhido o processo sempre chegara ao numero 1 em algum momento

     */
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero inteiro e positivo:");
        int n = obterNumeroValido(scanner);
        int contador = processoCollatz(n);
        System.out.printf("\nO total de passos até chegar a 1 foram %d passos.\n", contador);
        scanner.close();
        float x = 0.2f;
    }
    public static int obterNumeroValido(Scanner scanner) {
        int n;

        while (true) {
            System.out.println("Digite um numero inteiro e positivo:");
            n = scanner.nextInt();
            if (n >= 1) {
                System.out.println("Numero valido");
                break;
            } else {
                System.out.println("numero invalido, tente novamente");
            }
        }
        return n;
    }
    public static int processoCollatz(int n) {
        int contador = 0;
        System.out.println("Iniciando o processo de Collatz:");
        System.out.println(n);

        while (n != 1) {
            if (n % 2 == 0) {
                n = (n / 2);
            } else {
                n = (n * 3) + 1;
            }
            contador = contador + 1;
            System.out.print("->" + n);
        }
        return contador;
    }
}