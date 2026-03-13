package ItemPedido;

public class Main {

    public static void main(String[] args) {

        Pedido pedido1 = new PedidoBuilder()
                .tipoHamburguer()
                .tamanhoM()
                .addItem("X-Bacon")
                .tipoPao("BRIOCHE")
                .pagarComPix()
                .entregaDelivery("Rua do Reboco")
                .comObservacao("sem ovo")
                .build();
        pedido1.printResumo();

        Pedido pedido2 = new PedidoBuilder()
                .tipoPizza()
                .tamanhoG()
                .addItem("Pizza Calabresa")
                .tipoMassa("FINA")
                .comBordaRecheada()
                .pagarComCartao()
                .entregaRetirada()
                .comCupom("12354")
                .build();
        pedido2.printResumo();

        Pedido pedido3 = new PedidoBuilder()
                .tipoHamburguer()
                .tamanhoP()
                .addItem("X-Tudo")
                .tipoPao("TRADICIONAL")
                .pagarComDinheiro()
                .comTrocoPara(100)
                .entregaRetirada()
                .build();
        pedido3.printResumo();
    }
}
