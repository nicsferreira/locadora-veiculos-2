package pi_locadoraveiculos_bd2;

import java.math.BigDecimal;
import model.TipoVeiculo;
import model.Veiculo;

public class TestVeiculoMain {

    public static void main(String[] args) {
        Veiculo v = new Veiculo("Gol", "Volkswagen", TipoVeiculo.HATCH, 2018,
                "Prata", 4, "ABC-1234", new BigDecimal("120.50"));
        v.setId(1);
        System.out.println(v);
        System.out.println("Disponível? " + v.isDisponivel());
    }
    
}
