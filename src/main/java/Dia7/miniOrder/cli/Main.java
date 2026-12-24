package Dia7.miniOrder.cli;

import java.math.BigDecimal;
import java.util.Scanner;

import Dia7.miniOrder.dominio.Pedido;
import Dia7.miniOrder.aplicacao.ConfirmarPedido;
import Dia7.miniOrder.dominio.Item;
import Dia7.miniOrder.dominio.Produto;
import Dia7.miniOrder.infra.CatalogoEmMemoria;
import Dia7.miniOrder.infra.PedidoRepositoryEmMemoria;

public class Main {
    public static void main(String[] args) {
        CatalogoEmMemoria catalogoEmMemoria = new CatalogoEmMemoria();
        PedidoRepositoryEmMemoria pedidoRepositoryEmMemoria = new PedidoRepositoryEmMemoria();
        ConfirmarPedido confirmarPedido = new ConfirmarPedido(pedidoRepositoryEmMemoria);
        Pedido pedido = new Pedido();
        Scanner scanner = new Scanner(System.in);

        System.out.println("1 | Cadastrar produto");
        System.out.println("2 | Listar produtos");
        System.out.println("3 | Buscar produto por SKU");
        System.out.println("4 | Criar pedido");
        System.out.println("5 | Adicionar produto ao pedido");
        System.out.println("6 | Consultar total do pedido");
        System.out.println("7 | Confirmar pedido");
        System.out.println("8 | Cancelar pedido");
        System.out.println("0 | Encerrar aplicação");
        System.out.println("");
        System.out.println("Escolha uma opção: ");
        
        int escolha = scanner.nextInt();
        
        switch (escolha) {
            case 1:
                System.out.println("Atribua um indentificador para o preduto: ");
                String sku = scanner.nextLine();
                
                System.out.println("Atribua um nome para o produto: ");
                String nome = scanner.nextLine();
                
                System.out.println("Atribua um preço ao produto: ");
                BigDecimal preco = scanner.nextBigDecimal();

                System.out.println("Adicione a quantidade que esse produto tem em estoque: ");
                int quantidade = scanner.nextInt();

                Produto produto = new Produto(sku, nome, preco, quantidade);
                catalogoEmMemoria.cadastrar(produto);
                break;
            case 2:        
                catalogoEmMemoria.listar();
                break;
            case 3:
                System.out.println("Informe o SKU do produto: ");
                String skuBusca = scanner.nextLine();
                catalogoEmMemoria.buscarProdutoSku(skuBusca);
                break;
            case 4:
                System.out.println(catalogoEmMemoria.listar());

                System.out.println("Informe o SKU do produto que deseja pedir: ");
                String skuPedido = scanner.nextLine();

                Produto produtoEscolhido = catalogoEmMemoria.buscarProdutoSku(skuPedido)
                        .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado para o SKU informado."));
                
                System.out.println("Quantos produtos você gostaria de comprar: ");
                int quantidadeEscolhida = scanner.nextInt();

                Item item = new Item(produtoEscolhido, quantidadeEscolhida);

                break;
                
            case 5:
                System.out.println(catalogoEmMemoria.listar());

                System.out.println("Informe o SKU do produto que deseja pedir: ");
                String skuPedidoSelecionado = scanner.nextLine();

                Produto produtoSelecionado = catalogoEmMemoria.buscarProdutoSku(skuPedidoSelecionado)
                        .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado para o SKU informado."));
                
                System.out.println("Quantos produtos você gostaria de comprar: ");
                int quantidadeSelecionada = scanner.nextInt();

                Item itemAdicionado = new Item(produtoSelecionado, quantidadeSelecionada);

                pedido.adicionarItem(itemAdicionado);
                break;
            case 6:
                System.out.println(pedido.total());                
                break;
            case 7:
                pedido.confirmar();
                System.out.println("Pedido confirmado!");
                
            case 8:
                pedido.cancelar();
                System.out.println("O seu pedido foi cancelado com sucesso");
            case 0:
                break;
            default:
                throw new AssertionError();
        }
    }
}
