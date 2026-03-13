package ItemPedido;

import java.util.List;

public class Pedido {

    private final String tipo;
    private final String tamanho;
    private final String pagamento;
    private final List<String> itens;
    private final String tipoPao;
    private final String tipoMassa;
    private final boolean bordaRecheada;
    private final String entrega;
    private final String enderecoEntrega;
    private final String cupom;
    private final String observacao;
    private final Double trocoPara;

    public Pedido(String tipo, String tamanho, String pagamento, List<String> itens,
                  String tipoPao, String tipoMassa, boolean bordaRecheada,
                  String entrega, String enderecoEntrega, String cupom,
                  String observacao, Double trocoPara) {

        this.tipo = tipo;
        this.tamanho = tamanho;
        this.pagamento = pagamento;
        this.itens = itens;
        this.tipoPao = tipoPao;
        this.tipoMassa = tipoMassa;
        this.bordaRecheada = bordaRecheada;
        this.entrega = entrega;
        this.enderecoEntrega = enderecoEntrega;
        this.cupom = cupom;
        this.observacao = observacao;
        this.trocoPara = trocoPara;
    }

    public void printResumo() {

        System.out.println("====== PEDIDO ======");
        System.out.println("Tipo: " + tipo);
        System.out.println("Tamanho: " + tamanho);
        System.out.println("Itens:");

        for(String item : itens){
            System.out.println("- " + item);
        }
        if(tipoPao != null)
            System.out.println("Pão: " + tipoPao);

        if(tipoMassa != null)
            System.out.println("Massa: " + tipoMassa);

        if(bordaRecheada)
            System.out.println("Borda recheada: SIM");

        System.out.println("Pagamento: " + pagamento);

        if(trocoPara != null)
            System.out.println("Troco para: " + trocoPara);

        System.out.println("Entrega: " + entrega);

        if(enderecoEntrega != null)
            System.out.println("Endereço: " + enderecoEntrega);

        if(cupom != null)
            System.out.println("Cupom: " + cupom);

        if(observacao != null)
            System.out.println("Observação: " + observacao);

        System.out.println("===============================");
    }
}