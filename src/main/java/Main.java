import java.util.Scanner;
//TODO consertar exclusão
public class Main {

    static Scanner sc = new Scanner(System.in);

    void main() {
        // PRODUTOS CADASTRADOS PARA TESTE
        String[][] estoque = new String[5][3];
        estoque[0][0] = "THINKPAD L14 GEN2";
        estoque[0][1] = "2000.0";
        estoque[0][2] = "10";
        estoque[1][0] = "RAM 2X8GB DDR5";
        estoque[1][1] = "10000.0";
        estoque[1][2] = "2";
        estoque[4][0] = "AGUA";
        estoque[4][1] = "2.0";
        estoque[4][2] = "10";

        int opcao;

        while (true){
            Exibir.desenharMenu();

            opcao = Utils.lerInt("Digite a opção:");

            switch (opcao){
                case 0 -> System.exit(0);
                case 1 -> Exibir.desenharEstoque(estoque);
                case 2 -> Inserir.criarProduto(estoque);
                case 3 -> Editar.editarProduto(estoque);
                case 4 -> Excluir.opcaoExcluir(estoque, Utils.lerInt("Insira o ID para excluir:"));
                default -> {
                    System.out.println("Opção inválida");
                    Utils.aguarde(1);
                }
            }
        }
    }
}
