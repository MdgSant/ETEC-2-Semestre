public class Tecnico {
        String nome;
        String telefone;
        String email;

        //Método sem retorno
        void exibirInformacoes(){
                System.out.println("----------------------------------------------");
                System.out.println("Nome: " + nome);
                System.out.println("Telefone: " + telefone);
                System.out.println("Email: " + email);
        }

        //Método com retorno - 1
        String exibirDados(){
                String texto = "----------------------------------------------";
                texto += "\nNome: " + nome;
                texto += "\nTelefone: " + telefone;
                texto += "\nEmail: " + email;
                return texto;
        }

        //método com retorno - 2
        String exibirDados2(){
                return "\n----------------------------------------------"
                + "\nNome: " + nome
                + "\nTelefone: " + telefone
                + "\nEmail: " + email;
        }

        //Método sem retorno que recebe parâmetro
        void cadastrarTecnico(String nome/*, String email, String telefone*/){
                this.nome = nome;
                /*
                this.email = email;
                this.telefone = telefone;
                */
        }

}
