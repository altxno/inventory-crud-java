public class Excluir {

    /**
     * Menu com as opções de exclusão (pacial ou total), e validação/verificação de dados <p>
     *     Redireciona para a função
     * @param estoque matriz contendo os dados do estoque
     * @return o estoque modificado
     */
    public static String[][] opcaoExcluir(String[][] estoque){
        int idProduto = Utils.lerInt("Insira o ID para excluir:");
        if (idProduto > estoque.length-1 || idProduto < 0){
            System.out.println("ID inválido");
            Utils.aguarde(3);
            return estoque;
        }
        if (Utils.vazio(estoque)){
            System.out.println("Não há nada para excluir!");
            Utils.aguarde(3);
            return estoque;
        }
        if (estoque[idProduto][0]==null){
            System.out.println("Não há nada para excluir!");
            Utils.aguarde(3);
            return estoque;
        }

        System.out.printf("[%s] DESC:%s QUANTIDADE: %s un %n", idProduto, estoque[idProduto][0], estoque[idProduto][2]);
        System.out.println("1. Excluir algumas unidades\n2. Excluir produto");
        int opcao = Utils.lerInt("Digite a opção:");

        switch (opcao) {
            case 1 -> excluirQuantidade(estoque, idProduto);
            case 2 -> excluirProduto(estoque, idProduto);
            default -> {
                System.out.println("Opção inválida");
                Utils.aguarde(3);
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
        int quantidadeAtual = Integer.parseInt(estoque[idProduto][2]);
        int quantidadeExcluir;

        while(true){
            quantidadeExcluir = Utils.lerQuantidade("Informe a quantidade que deseja excluir do produto ["+idProduto+"]");
            if (quantidadeAtual < quantidadeExcluir){
                System.out.println("Você não pode excluir mais do que você tem!");
                Utils.aguarde(3);
                continue;
            } else if (quantidadeAtual == quantidadeExcluir){
                return excluirProduto(estoque, idProduto);
            }
            break;
        }

        int quantidadeNova = quantidadeAtual - quantidadeExcluir;
        String strQuantidadeNova = String.valueOf(quantidadeNova);
        estoque[idProduto][2] = strQuantidadeNova;

        System.out.println(quantidadeExcluir+" unidade(s) excluídas");
        Utils.aguarde(3);
        return estoque;
    }

}
