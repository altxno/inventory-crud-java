import java.util.Scanner;

public class Exibir {

    public static void desenharMenu() {
        System.out.println("""
                >>>>>> Sistema de estoque 1.0 <<<<<<
                1 - CONSULTAR ESTOQUE
                2 - INSERIR NOVO PRODUTO
                3 - EDITAR PRODUTO
                4 - EXCLUIR PRODUTOS
                0 - SAIR
                """);
    }

    /**
     * Exibe no console a tabela formatada com todos os itens do estoque.<p>
     *     Caso o estoque esteja vazio, imprime uma mensagem de aviso e encerra
     *     a execução.<br>
     *     Caso o contrário, imprime os detalhes de cada produto e o valor e
     *     volume total do estoque.
     * @param estoque matriz bidimensional de {@code String} que representa os dados
     *                dos produtos em estoque (id, descrição, preço, quantidade).
     */
    public static void desenharEstoque(String[][] estoque) {
        if (Utils.vazio(estoque)) {
            System.out.println("O estoque está vazio!");
            Utils.aguarde(3);
            return;
        }

        System.out.printf("%-3s | %-30s | %-10s | %-10s | %-10s%n", "ID", "DESCRIÇÃO", "PREÇO UNIT", "QUANTIDADE", "TOTAL EM R$");
        for (int i = 0; i < estoque.length; i++) {
            if (estoque[i][0] == null) {
                continue;
            }

            System.out.printf("[%d] | %-30s | %-10s | %-10s | %-10s %n",
                    i,
                    estoque[i][0],
                    estoque[i][1],
                    estoque[i][2],
                    Utils.valorEstoque(estoque, i)
            );
        }
        System.out.println("\nVolume total do estoque: " + Utils.volumeTotalEstoque(estoque));
        System.out.println("Valor total do estoque: R$" + Utils.valorTotalEstoque(estoque) + "\n");
        Utils.aguarde(2);
        System.out.println("Pressione ENTER para continuar");
        Scanner sc = new Scanner(System.in);
        sc.nextLine();
    }


}
