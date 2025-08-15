import java.util.Scanner;

public class Calculo {
    public static void main(String[] args) {
        Equacao equacao = new Equacao();

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o valor de a: ");
        equacao.a = ler.nextInt();
        System.out.println("Digite o valor de b: ");
        equacao.b = ler.nextInt();
        System.out.println("Digite o valor de c: ");
        equacao.c = ler.nextInt();

        equacao.calcDelta();

        System.out.println(equacao.raiz());

        equacao.calcfinal();
    }
}
