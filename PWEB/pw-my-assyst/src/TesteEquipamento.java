public class TesteEquipamento {
    public static void main(String[] args) {
        Cliente cliente =  new Cliente();
        cliente.nome = "Neo Cortex";
        cliente.email = "Neo.Cortex@gmail.com";
        cliente.telefone = "952369523";

        Equipamento geladeira = new Equipamento();
        geladeira.marca = "consul";
        geladeira.modelo = "Tsunami";
        geladeira.numeroSerie = "12345678995";
        geladeira.cliente = cliente;
        System.out.println("A geladeira " + geladeira.modelo + " pertence ao cliente: " + geladeira.cliente.nome);
    }
}
