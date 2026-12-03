public class Inserir {

    /**
     * Insere os dados de um produto em um determinado índice escolhido via entrada pelo console<p>
     *     Contem validação espacial
     * @param estoque matriz que representa o estoque de produtos
     */
    public static void criarProduto(String[][] estoque){
        boolean editando = false;
        int idLivre = -1;
        for (int i = 0; i < estoque.length; i++) {
            if (estoque[i][0] == null){
                idLivre = i;
                break;
            }
        }

        if (idLivre == -1){
            System.out.println("Todos os espaços cheios! Exclua algo para continuar");
            Utils.aguarde(3);
            return;
        }

        for (int i = 0; i < estoque[i].length; i++) {
            switch (i){
                case 0 -> estoque[idLivre][i] = Utils.lerDescricao(estoque, "Digite a descrição:", editando);
                case 1 -> estoque[idLivre][i] = String.valueOf(Utils.lerPreco("Digite o preço:"));
                case 2 -> estoque[idLivre][i] = String.valueOf(Utils.lerQuantidade("Digite a quantidade:"));
            }
        }
        System.out.printf("Produto inserido no ID: [%s]%n", idLivre);
        Utils.aguarde(3);
    }


}
