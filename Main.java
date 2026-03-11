import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite o valor dos ingressos inteiros: ");
        String valorInteiro = teclado.next();

        valorInteiro = valorInteiro.replace(",", ".");

        double ingressoInteiro = Double.parseDouble(valorInteiro);

        System.out.println("Digite o valor dos ingressos meia-entrada: ");
        String valorMeiaEntrada = teclado.next();

        valorMeiaEntrada = valorMeiaEntrada.replace(",", ".");

        double ingressoMeiaEntrada = Double.parseDouble(valorMeiaEntrada);

        System.out.println("Digite a quantidade de ingressos inteiros: ");
        int quantidadeIngressoInteiro = teclado.nextInt();

        System.out.println("Digite a quantidade de meios inteiros: ");
        int quantidadeMeiaEntrada = teclado.nextInt();

        double totalIngressosInteiros = quantidadeIngressoInteiro*ingressoInteiro;
        double totalMeiaEntrada = ingressoMeiaEntrada*quantidadeMeiaEntrada;

        System.out.println("Valor total arrecadado com os ingressos inteiros " +  totalIngressosInteiros);
        System.out.println("Valor total arrecadado com os ingressos meia-entrada: " +  totalMeiaEntrada);

        double valorTotal = totalIngressosInteiros+totalMeiaEntrada;

        System.out.println("Valor total arrecadado na sessão: " + valorTotal);

        double mediaValores = (totalIngressosInteiros+totalMeiaEntrada)/(quantidadeIngressoInteiro+quantidadeMeiaEntrada);

        System.out.printf("Valor médio pago por ingresso: " +  mediaValores);

    }
}
