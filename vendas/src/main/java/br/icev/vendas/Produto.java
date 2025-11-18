package br.icev.vendas;

import java.math.BigDecimal;
import java.util.Objects;

public class Produto {

    private String codigo;
    private String nome;
    private BigDecimal precoUnitario;

    public Produto(String codigo, String nome, BigDecimal precoUnitario) {

        if (codigo == null || codigo.isEmpty()) {
            throw new IllegalArgumentException("Código inválido");
        }


        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Nome inválido");
        }


        if (precoUnitario == null) {
            throw new NullPointerException("Preço não pode ser nulo");
        }


        if (precoUnitario.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Preço inválido");
        }

        this.codigo = codigo;
        this.nome = nome;
        this.precoUnitario = precoUnitario;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Produto)) return false;
        Produto produto = (Produto) o;
        return codigo.equals(produto.codigo);
    }

    @Override
    public int hashCode() {
        return codigo.hashCode();
    }
}
