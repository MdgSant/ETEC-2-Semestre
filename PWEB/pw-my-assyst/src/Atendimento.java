import java.util.Scanner;

public class Atendimento
{
    public static void main(String[] args) {
        //cadastro tecnico
        Tecnico tecnico = new Tecnico();
        tecnico.nome = "Zé Bétio";
        tecnico.email = "Zé_Bétio@asstencia.com";
        tecnico.telefone = "940028922";

        Tecnico tecnico2 = new Tecnico();
        tecnico2.nome = "aku aku";
        tecnico2.email = "akuaku@asstencia.com";
        tecnico2.telefone = "975318642";

        //cadastro cliente

        /*Mostrar tecnico
        System.out.println("Tecnicos: ");
        System.out.println("----------------------------------------------");
        System.out.println("Nome: " + tecnico.nome);
        System.out.println("Telefone: " + tecnico.telefone);
        System.out.println("Email: " + tecnico.email);

        System.out.println("Tecnicos: ");
        System.out.println("----------------------------------------------");
        System.out.println("Nome: " + tecnico2.nome);
        System.out.println("Telefone: " + tecnico2.telefone);
        System.out.println("Email: " + tecnico2.email);

        //Chamando método
        System.out.println("Tecnicos: ");
        tecnico.exibirInformacoes();
        tecnico2.exibirInformacoes();

        //Chamando método com retorno - 1 : Com variável
        System.out.println(tecnico.exibirDados());
        System.out.println(tecnico2.exibirDados());

        //Chamando método com retorno - 2 : Sem variável
        System.out.println(tecnico.exibirDados2());
        System.out.println(tecnico2.exibirDados2());
        */
        Scanner ler = new Scanner(System.in);
        Tecnico t3 = new Tecnico();
        System.out.println("Informe os dados do Técnico: ");
        t3.cadastrarTecnico(ler.nextLine());
        System.out.println(t3.exibirDados2());
    }
}
