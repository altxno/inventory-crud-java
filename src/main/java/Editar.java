
public class Editar {

        public static void editarProduto(String[][] estoque){

            if (Utils.vazio(estoque)){
                System.out.println("Não há nada para editar!");
                Utils.aguarde(2);
                return;
            }
            int idEscolhido = Utils.lerInt("Digite o ID do produto para editar:");

            if (idEscolhido < 0 || idEscolhido > estoque.length-1){
                System.out.println("ID inválido");
                Utils.aguarde(3);
                return;
            }
            if (estoque[idEscolhido][0] == null){
                System.out.println("Não há nada nesse ID para editar");
                Utils.aguarde(3);
                return;
            }
            System.out.printf("Editando [%s] - DESC:%s - VALOR:R$%s - QTD:%s %n", idEscolhido, estoque[idEscolhido][0], estoque[idEscolhido][1], estoque[idEscolhido][2]);
            for (int i = 0; i < estoque[i].length; i++) {
                switch (i){
                    case 0 -> estoque[idEscolhido][i] = Utils.lerDescricao(estoque, "[EDITAR] Digite a descrição:", idEscolhido);
                    case 1 -> estoque[idEscolhido][i] = String.valueOf(Utils.lerPreco("[EDITAR] Digite o preço:"));
                    case 2 -> estoque[idEscolhido][i] = String.valueOf(Utils.lerQuantidade("[EDITAR] Digite a quantidade:"));
                }
            }
            System.out.printf("Produto editado no ID: [%s]%n", idEscolhido);
            Utils.aguarde(3);
        }






}
