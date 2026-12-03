public class Excluir {

    static int c = 0;

    public static String[][] opcaoExcluir(String[][] estoque, int idProduto){
        if (Utils.vazio(estoque)){
            System.out.println("Não há nada para excluir!");
            Utils.aguarde(3);
            return estoque;
        }
        if (idProduto > estoque.length-1){
            System.out.println("ID inválido");
            Utils.aguarde(3);
            return estoque;
        }
        if (estoque[idProduto][0]==null){
            System.out.println("Não há nada para excluir!");
            Utils.aguarde(3);
            return estoque;
        }

        System.out.printf("[%s] %s %n", idProduto, estoque[idProduto][0]);
        System.out.println("""
                1. Excluir algumas unidades
                2. Excluir produto
                """);
        int opcao = Utils.lerInt("Digite a opção:");


        switch (opcao) {
            case 1 -> excluirQuantidade(estoque, idProduto);
            case 2 -> excluirProduto(estoque, idProduto);
            default -> {
                System.out.println("Opção inválida");
                return estoque;
            }
        }
        return estoque;
    }

    public static String[][] excluirProduto(String[][] estoque, int idProduto){



        estoque[idProduto][0] = null;
        estoque[idProduto][1] = null;
        estoque[idProduto][2] = null;

        System.out.println("Produto excluído!");
        Utils.aguarde(3);
        return estoque;
    }

    public static String[][] excluirQuantidade(String[][] estoque, int idProduto){
        int quantidadeExcluir = Utils.lerQuantidade("Informe a quantidade que deseja excluir do produto ["+idProduto+"]");
        int valorAntigo = Integer.parseInt(estoque[idProduto][2]);
        int valorNovo = valorAntigo - quantidadeExcluir;

        if (valorAntigo < quantidadeExcluir){
            System.out.println("Você não pode excluir mais do que você tem!");
            valorNovo = 0;
            excluirQuantidade(estoque, idProduto);
        } else if (valorAntigo == quantidadeExcluir){
            return excluirProduto(estoque, idProduto);
        }

        String strValorNovo = String.valueOf(valorNovo);
        estoque[idProduto][2] = strValorNovo;

        System.out.println(c==0? quantidadeExcluir+" unidade(s) excluídas":"");
        c++;
        Utils.aguarde(3);
        return estoque;
    }

}
