package Dia7.miniOrder.cli;

import java.math.BigDecimal;
import java.util.Scanner;
import java.util.UUID;

import Dia7.miniOrder.aplicacao.ConfirmarPedido;
import Dia7.miniOrder.dominio.Item;
import Dia7.miniOrder.dominio.Pedido;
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
        int escolha;

        do{ 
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
            
            escolha = scanner.nextInt();
            scanner.nextLine();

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
                    System.out.println(catalogoEmMemoria.listar());
                    break;

                case 3:
                    System.out.println("Informe o indentificador do produto: ");
                    String skuBusca = scanner.nextLine();
                    System.out.println(catalogoEmMemoria.buscarProdutoSku(skuBusca));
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
                    pedido.adicionarItem(item);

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
                    UUID idDoPedido = pedido.id();
                    Pedido pedidoRetornado = pedidoRepositoryEmMemoria.buscarPorId(idDoPedido);

                    if ( pedidoRetornado == null){
                        pedido.adicionarItem(itemAdicionado);
                    } else {
                        System.out.println("Esse pedido já está em andamento");
                    }
                    
                    break;
                    
                case 6:
                    UUID idProcurado = pedido.id();
                    Pedido pedidoProcurado = pedidoRepositoryEmMemoria.buscarPorId(idProcurado);

                    if ( pedidoProcurado != null){
                        System.out.println(pedido.total());
                    } else {
                        System.out.println("Esse pedido não existe");
                    }
                    
                    break;
                    
                case 7:
                    confirmarPedido.executar(pedido);
                    System.out.println("Pedido confirmado!");
                    
                    break;
                    
                case 8:
                    UUID idACancelar = pedido.id();
                    Pedido pedidoACancelar = pedidoRepositoryEmMemoria.buscarPorId(idACancelar);

                    if ( pedidoACancelar != null){
                        pedido.cancelar();
                        System.out.println("O seu pedido foi cancelado com sucesso");
                    } else {
                        System.out.println("Esse pedido não existe");
                    }

                    break;

                case 0:
                    break;
                default:
                    throw new IllegalArgumentException("Insira um opção valida");
            }
        } while (escolha != 0);
        scanner.close();
    }
}
