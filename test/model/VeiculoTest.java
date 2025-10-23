package model;

import java.math.BigDecimal;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class VeiculoTest {

    @Test
    public void testCalcularValorLocacao() {
        Veiculo veiculo = new Veiculo(
                "Modelo X",
                "Fabricante Y",
                TipoVeiculo.CARRO_PASSEIO,
                2022,
                "Preto",
                4,
                "ABC-1234",
                new BigDecimal("150.00")
        );

        int dias = 3;

        BigDecimal valor = veiculo.calcularValorLocacao(dias);

        assertEquals(new BigDecimal("450.00"), valor);
    }

    @Test
    public void testCalcularValorLocacaoComDiasInvalidos() {
        Veiculo veiculo = new Veiculo(
                "Modelo X",
                "Fabricante Y",
                TipoVeiculo.CARRO_PASSEIO,
                2022,
                "Preto",
                4,
                "ABC-1234",
                new BigDecimal("150.00")
        );

        assertThrows(IllegalArgumentException.class, () -> {
            veiculo.calcularValorLocacao(0);
        });
    }

    @Test
    public void testVerificarDisponibilidade() {
        Veiculo veiculoDisponivel = new Veiculo();
        veiculoDisponivel.setDisponivel(true);
        assertTrue(veiculoDisponivel.isDisponivel());

        Veiculo veiculoIndisponivel = new Veiculo();
        veiculoIndisponivel.setDisponivel(false);
        assertFalse(veiculoIndisponivel.isDisponivel());
    }

    @Test
    public void testValidarPlaca() {
        Veiculo veiculoValido = new Veiculo();
        veiculoValido.setPlaca("ABC-1234");
        assertTrue(veiculoValido.validarPlaca());

        Veiculo veiculoInvalido = new Veiculo();
        veiculoInvalido.setPlaca("123-ABCD");
        assertFalse(veiculoInvalido.validarPlaca());

        Veiculo veiculoNulo = new Veiculo();
        veiculoNulo.setPlaca(null);
        assertFalse(veiculoNulo.validarPlaca());
    }
}
