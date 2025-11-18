package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Carrinho {

    private final Map<Produto, Integer> itens = new HashMap<>();

    public void adicionar(Produto produto, int quantidade) throws QuantidadeInvalidaException {
        Objects.requireNonNull(produto, "produto não pode ser nulo");
        if (quantidade <= 0) throw new QuantidadeInvalidaException("Quantidade inválida");

        itens.put(produto, itens.getOrDefault(produto, 0) + quantidade);
    }

    public BigDecimal getSubtotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<Produto, Integer> e : itens.entrySet()) {
            BigDecimal preco = e.getKey().getPrecoUnitario();
            int qtd = e.getValue();
            total = total.add(preco.multiply(BigDecimal.valueOf(qtd)));
        }
        return UtilDinheiro.arredondar2(total);
    }

    public BigDecimal getTotalCom(PoliticaDesconto politica) {
        BigDecimal subtotal = getSubtotal();
        BigDecimal total = politica.aplicar(subtotal);
        if (total == null) total = BigDecimal.ZERO;
        if (total.compareTo(BigDecimal.ZERO) < 0) total = BigDecimal.ZERO;
        return UtilDinheiro.arredondar2(total);
    }


    public int getTotalItens() {
        return itens.values().stream().mapToInt(Integer::intValue).sum();
    }
}
