package db;

public class Teste {
    public static void main(String[] args) {
        // CreateVendedor teste = new CreateVendedor();
        // // troque os valores pelos que você quiser testar
        // teste.inserir("Macaco Curioso", "macaco@exemplo.com", "senha123");

        //  ReadVendedor teste = new ReadVendedor();
        //  teste.listar();

        // UpdateVendedor teste = new UpdateVendedor();
        // teste.atualizar(2, "Hector");

        DeletVendedor teste = new DeletVendedor();
        teste.deletar(2);
    }
}
