package br.icev.vendas;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class UtilDinheiro {

    public static BigDecimal arredondar2(BigDecimal valor) {
        if (valor == null) return BigDecimal.ZERO;

        return valor.setScale(2, RoundingMode.HALF_UP);
    }
}
