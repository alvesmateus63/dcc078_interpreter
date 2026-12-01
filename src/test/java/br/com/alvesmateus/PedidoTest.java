package br.com.alvesmateus;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void deveCalcularPrecoComFormula() {
        Pedido pedido = new Pedido();
        pedido.setPeso(5.0);
        pedido.setTaxaEntrega(10.0);

        assertEquals(70.0, pedido.calcularPreco());
    }

    @Test
    void deveCalcularPrecoSemTaxaEntrega() {
        Pedido pedido = new Pedido();
        pedido.setPeso(2.5);
        pedido.setTaxaEntrega(0.0);

        assertEquals(30.0, pedido.calcularPreco());
    }
}
