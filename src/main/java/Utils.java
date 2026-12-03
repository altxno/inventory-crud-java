import java.util.Objects;
import java.util.Scanner;
public class Utils {

    static Scanner sc = new Scanner(System.in);

    /**
     * Recebe um valor de segundos em {@code int} e converte para milésimos,
     * após isso, pausa a thread atual com base nesse valor
     * @param segundos valor em {@code int} que representa segundos
     */
    public static void aguarde(int segundos) {
        try {
            Thread.sleep(segundos * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Verifica se a matriz de estoque está completamente vazia.
     * <p>
     *     A função percorre todas as linhas e colunas da matriz a procura
     *     de algum elementro diferente de {@code null}.
     * @param estoque matriz bidimensional de {@code String} representando
     *                o estoque a ser verificado.
     * @return {@code true} se todas as posições da matriz forem {@code null} <br>
     *         {@code false} caso exista pelo menos um item preenchido.
     */
    public static boolean vazio(String[][] estoque) {
        boolean vazio = true;
        for (int i = 0; i < estoque.length; i++) {
            for (int j = 0; j < estoque[i].length; j++) {
                if (estoque[i][j] != null) {
                    return !vazio;
                }
            }
        }
        return vazio;
    }

    /**
     * Calcula o volume total de itens disponíveis no estoque<p>
     * Percorre a matriz de estoque e soma o valor no índice referente a quantidade <br>
     * Caso o índice contenha um valor nulo, o loop o ignora e vai para a próxima iteração
     * @param estoque matriz bidimensional de {@code String} contendo os dados
     *                dos produtos, onde a coluna de índice 2 representa a
     *                quantidade de cada item.
     * @return o somatório total de todas as quantidades em estoque.
     */
    public static int volumeTotalEstoque(String[][] estoque) {
        int volume = 0;
        for (int i = 0; i < estoque.length; i++) {
            if (estoque[i][2] == null) {
                continue;
            }
            volume += Integer.parseInt(estoque[i][2]);
        }
        return volume;
    }

    /**
     * Calcula o valor total dos itens disponíveis no estoque<p>
     * Percorre a matriz de estoque e soma o valor no índice referente ao preço.
     * Caso o índice contenha um valor nulo, o loop o ignora e vai para a próxima iteração
     * @param estoque matriz bidimensional de {@code String} contendo os dados
     *                dos produtos, onde a coluna de índice 1 representa o
     *                preço unitário de cada item.
     * @return o somatório total do valor de todos os produtos em estoque.
     */
    public static double valorTotalEstoque(String[][] estoque) {
        double valor = 0;
        for (int i = 0; i < estoque.length; i++) {
            if (estoque[i][1] == null) {
                continue;
            }
            valor += Double.parseDouble(valorEstoque(estoque, i));
        }
        return valor;
    }

    /**
     * Calcula o valor total de um item no estoque<p>
     * Percorre a matriz de estoque e soma o valor no índice referente ao preço.
     * Caso o índice contenha um valor nulo, o loop o ignora e vai para a próxima iteração
     * @param estoque matriz bidimencional de {@code String} contendo os dados dos produtos,
     *                onde a coluna de índice 1 representa o preço unitário e a coluna de
     *                índice 2 a quantidade.
     * @param idProduto o índice do produto
     * @return somatório do valor de um produto baseado na quantidade do mesmo.
     */
    public static String valorEstoque(String[][] estoque, int idProduto) {
        double preco = Double.parseDouble(estoque[idProduto][1]);
        int quantidade = Integer.parseInt(estoque[idProduto][2]);
        double total = preco * quantidade;
        return Double.toString(total);
    }

    /**
     * Captura e valida um {@code int}
     * @param msg mensagem para imprimir no console para o usuário
     * @return um inteiro válido (positivo ou negativo)
     */
    public static int lerInt(String msg){
        int inteiro;
        while (true){
            try {
                System.out.println(msg);
                String entrada = sc.nextLine().trim();
                inteiro = Integer.parseInt(entrada);
                break;
            } catch (NumberFormatException e){
                System.out.println("Opção inválida");
                aguarde(1);
            }
        }
        return inteiro;
    }

    /**
     * Captura e valida um preço {@code double}, utiliza regex para implementar um limite
     * de duas casas decimais e aceitar apenas digitos e o {@code char} '.', e verifica
     * se o valor está entre o limite definido.
     * @param msg mensagem para exibir no console para o usuário
     * @return o valor validado
     */
    public static double lerPreco(String msg){
        double valor;
        while (true){
            System.out.println(msg);
            String entrada = sc.nextLine().trim().replace(",",".");
            if (!entrada.matches("\\d{1,9}(\\.\\d{1,2})?")){
                System.out.println("Valor inválido");
                continue;
            }

            try {
                valor = Double.parseDouble(entrada);
            }catch (NumberFormatException e){
                System.out.println("Valor inválido");
                continue;
            }

            if (valor <= 0){
                System.out.println("O valor deve ser maior que 0!");
                continue;
            }
            if (valor > 1_000_000){
                System.out.println("O valor deve ser menor que um milhão!");
                continue;
            }
            break;
        }
        return valor;
    }

    /**
     * Captura e valida uma quantidade {@code int}, utiliza regex para aceitar apenas digitos.
     * Verifica se está entre os limites (quantidade negativa não permitida)
     * @param msg mensagem para exibir no console para o usuário
     * @return a quantidade validada
     */
    public static int lerQuantidade(String msg){
        int quantidade;

        while (true){
            System.out.println(msg);
            String entrada = sc.nextLine().trim().replace(" ", "");
            if (!entrada.matches("\\d+")){
                System.out.println("Deve conter apenas digitos");
                continue;
            }

            try {
                quantidade = Integer.parseInt(entrada);
            }catch (NumberFormatException e){
                System.out.println("Valor inválido");
                continue;
            }

            if (quantidade <= 0){
                System.out.println("Deve ser maior que 0!");
                continue;
            }
            if (quantidade > 1_000_000_000) {
                System.out.println("Deve ser menor que 1bi!");
                continue;
            }

            break;
        }
        return quantidade;
    }

    /**
     * Verifica se a descrição do produto atende aos requisitos<p>
     *     Limite de caracteres, se está vazio, se contem apenas digitos,
     *     e se já tem um produto cadastrado com o mesmo nome
     * @param estoque matriz que representa os produtos em estoque
     * @param msg mensagem para imprimir no console para o usuário
     * @param idEscolhido verifica se o parâmetro é diferente de -1,
     *                    se for significa que recebeu o ID e precisa validar
     *                    nomes duplicados na edição
     * @return descrição válida para um produto
     */
    public static String lerDescricao(String[][] estoque, String msg, int idEscolhido){

        boolean valido = false;
        String texto = "";

        while(!valido){
            try {
                System.out.println(msg);
                texto = sc.nextLine().trim().toUpperCase();
                if (texto.isBlank()){
                    throw new IllegalArgumentException("Está vazio");
                }
                if (texto.length() > 30){
                    throw new IllegalArgumentException("Descrição acima do limite (30)!");
                }
                if (texto.length() < 3){
                    throw new IllegalArgumentException("Descrição abaixo do limite (3)!");
                }
                if (texto.matches("\\d+")){
                    throw new IllegalArgumentException("A descrição não pode conter só digitos!");
                }

                if (idEscolhido != -1){
                    for (int i = 0; i < estoque.length; i++) {
                        if (Objects.equals(estoque[i][0], texto) && i != idEscolhido){
                            throw new IllegalArgumentException("Já existe um produto com esse nome!");
                        }
                    }
                }

                texto = texto.replaceAll("\\s+", " ");
                valido = true;

            }catch (IllegalArgumentException e){
                System.out.println("ENTRADA INVÁLIDA\n"+e.getMessage());
            }
        }

        return texto;
    }
}
