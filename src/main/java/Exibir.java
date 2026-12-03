import java.util.Scanner;

public class Exibir {

    public static void desenharMenu() {
        System.out.println("""
                +==================================+
                |              MENU                |
                +==================================+
                | #   OPÇÃO                        |
                +----------------------------------+
                | 1   CONSULTAR ESTOQUE            |
                | 2   INSERIR NOVO PRODUTO         |
                | 3   EDITAR PRODUTO               |
                | 4   EXCLUIR PRODUTO(S)           |
                | 0   SAIR                         |
                +==================================+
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

        System.out.println("+========================================================================================+");
        System.out.println("|                                  VISUALIZAR ESTOQUE                                    |");
        System.out.println("+========================================================================================+");
        System.out.println("|  #ID   PRODUTO                            PREÇO UNIT.    QTD.        TOTAL EM R$       |");
        System.out.println("+----------------------------------------------------------------------------------------+");
        for (int i = 0; i < estoque.length; i++) {
            if (estoque[i][0] == null) {continue;}
            System.out.printf("|  %d     %-30s     %-10s     %-10s  R$ %-14s |%n",
                    i,
                    estoque[i][0],
                    estoque[i][1],
                    estoque[i][2],
                    Utils.valorEstoque(estoque, i)
            );
        }
        System.out.println("+----------------------------------------------------------------------------------------+");
        System.out.printf("|  VOLUME TOTAL ....................................................%-19s  |%n", Utils.volumeTotalEstoque(estoque));
        System.out.printf("|  VALOR TOTAL .....................................................R$%-14s     |%n", Utils.valorTotalEstoque(estoque));
        System.out.println("+========================================================================================+");


        //print antigo abaixo
//        System.out.printf("%-3s | %-30s | %-10s | %-10s | %-10s%n", "ID", "DESCRIÇÃO", "PREÇO UNIT", "QUANTIDADE", "TOTAL EM R$");
//        for (int i = 0; i < estoque.length; i++) {
//            if (estoque[i][0] == null) {
//                continue;
//            }
//
//            System.out.printf("[%d] | %-30s | %-10s | %-10s | %-10s %n",
//                    i,
//                    estoque[i][0],
//                    estoque[i][1],
//                    estoque[i][2],
//                    Utils.valorEstoque(estoque, i)
//            );
//        }
//        System.out.println("\nVolume total do estoque: " + Utils.volumeTotalEstoque(estoque));
//        System.out.println("Valor total do estoque: R$" + Utils.valorTotalEstoque(estoque) + "\n");
        Utils.aguarde(2);
        System.out.println("Pressione ENTER para continuar");
        Scanner sc = new Scanner(System.in);
        sc.nextLine();
    }


}
