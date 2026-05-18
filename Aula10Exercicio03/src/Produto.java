// Nome: Mateus Augusto de Mello Orlandi
// RA: 1252211623445



public class Produto {

  
    String nome;
    double preco;
    int quantidadeEstoque;

    void vender(int quantidade) {
        
        if (quantidade <= quantidadeEstoque) {
            quantidadeEstoque = quantidadeEstoque - quantidade;
            System.out.println("Venda realizada! " + quantidade + " unidade(s) de " + nome + " vendida(s).");
        } else {
            System.out.println("Estoque insuficiente! Só temos " + quantidadeEstoque + " unidade(s) de " + nome + ".");
        }
    }

    void repor(int quantidade) {
        quantidadeEstoque = quantidadeEstoque + quantidade;
        System.out.println("Estoque reposto! " + quantidade + " unidade(s) adicionada(s).");
    }

    double calcularValorTotal() {
        return preco * quantidadeEstoque;
    }

    void exibirInformacoes() {
        System.out.println("Produto: " + nome + " | Preço: R$ " + preco + " | Estoque: " + quantidadeEstoque + " unidades");
        System.out.println("Valor total em estoque: R$ " + calcularValorTotal());
    }

 

    public static void main(String[] args) {

        Produto produto = new Produto();
        produto.nome = "Caneta Azul";
        produto.preco = 2.50;
        produto.quantidadeEstoque = 100;

        produto.vender(30);

        produto.exibirInformacoes();

        System.out.println(); 

        produto.vender(200);

        System.out.println(); 

        produto.repor(50);
        produto.exibirInformacoes();    
    }
}        
    


