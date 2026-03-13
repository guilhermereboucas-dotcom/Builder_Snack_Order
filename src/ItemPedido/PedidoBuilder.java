package ItemPedido;

import java.util.ArrayList;
import java.util.List;

public class PedidoBuilder {

    private String tipo;
    private String tamanho;
    private String pagamento;
    private List<String> itens = new ArrayList<>();
    private String tipoPao;
    private String tipoMassa;
    private boolean bordaRecheada;
    private String entrega;
    private String enderecoEntrega;
    private String cupom;
    private String observacao;
    private Double trocoPara;

    public PedidoBuilder tipoHamburguer(){
        this.tipo = "HAMBURGUER";
        return this;
    }
    public PedidoBuilder tipoPizza(){
        this.tipo = "PIZZA";
        return this;
    }
    public PedidoBuilder tamanhoP(){
        this.tamanho = "P";
        return this;
    }
    public PedidoBuilder tamanhoM(){
        this.tamanho = "M";
        return this;
    }
    public PedidoBuilder tamanhoG(){
        this.tamanho = "G";
        return this;
    }
    public PedidoBuilder pagarComPix(){
        this.pagamento = "PIX";
        return this;
    }
    public PedidoBuilder pagarComCartao(){
        this.pagamento = "CARTAO";
        return this;
    }
    public PedidoBuilder pagarComDinheiro(){
        this.pagamento = "DINHEIRO";
        return this;
    }
    public PedidoBuilder comTrocoPara(double valor){
        this.trocoPara = valor;
        return this;
    }
    public PedidoBuilder entregaDelivery(String endereco){
        this.entrega = "DELIVERY";
        this.enderecoEntrega = endereco;
        return this;
    }
    public PedidoBuilder entregaRetirada(){
        this.entrega = "RETIRADA";
        this.enderecoEntrega = null;
        return this;
    }
    public PedidoBuilder tipoPao(String pao){
        this.tipoPao = pao;
        return this;
    }
    public PedidoBuilder tipoMassa(String massa){
        this.tipoMassa = massa;
        return this;
    }
    public PedidoBuilder comBordaRecheada(){
        this.bordaRecheada = true;
        return this;
    }
    public PedidoBuilder semBordaRecheada(){
        this.bordaRecheada = false;
        return this;
    }
    public PedidoBuilder addItem(String item){
        this.itens.add(item);
        return this;
    }
    public PedidoBuilder comCupom(String cupom){
        this.cupom = cupom;
        return this;
    }
    public PedidoBuilder comObservacao(String obs){
        this.observacao = obs;
        return this;
    }
    public Pedido build(){
        if(tipo == null)
            throw new IllegalStateException("Tipo do pedido obrigatório");

        if(!tipo.equals("HAMBURGUER") && !tipo.equals("PIZZA"))
            throw new IllegalStateException("Tipo inválido");

        if(tamanho == null)
            throw new IllegalStateException("Tamanho obrigatório");

        if(!tamanho.equals("P") && !tamanho.equals("M") && !tamanho.equals("G"))
            throw new IllegalStateException("Tamanho inválido");

        if(pagamento == null)
            throw new IllegalStateException("Pagamento obrigatório");

        if(!pagamento.equals("PIX") && !pagamento.equals("CARTAO") && !pagamento.equals("DINHEIRO"))
            throw new IllegalStateException("Pagamento inválido");

        if(itens.size() < 1)
            throw new IllegalStateException("Pedido deve ter pelo menos 1 item");

        if(tipo.equals("HAMBURGUER")){
            if(tipoPao == null)
                throw new IllegalStateException("Hamburguer precisa de tipo de pão");

            if(bordaRecheada)
                throw new IllegalStateException("Hamburguer não pode ter borda recheada");
            tipoMassa = null;
        }

        if(tipo.equals("PIZZA")){
            if(tipoMassa == null)
                throw new IllegalStateException("Pizza precisa de tipo de massa");
            tipoPao = null;
        }

        if(entrega == null)
            throw new IllegalStateException("Tipo de entrega obrigatório");

        if(entrega.equals("DELIVERY") && enderecoEntrega == null)
            throw new IllegalStateException("Delivery precisa de endereço");

        if(entrega.equals("RETIRADA") && enderecoEntrega != null)
            throw new IllegalStateException("Retirada não deve ter endereço");

        if(!pagamento.equals("DINHEIRO") && trocoPara != null)
            throw new IllegalStateException("Troco só permitido para pagamento em dinheiro");

        if(pagamento.equals("DINHEIRO") && trocoPara != null && trocoPara <= 0)
            throw new IllegalStateException("Troco deve ser maior que 0");

        return new Pedido(tipo, tamanho, pagamento, itens, tipoPao, tipoMassa,
                bordaRecheada, entrega, enderecoEntrega, cupom, observacao, trocoPara);
    }
}