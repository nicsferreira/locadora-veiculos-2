package test;

import model.TipoVeiculo;
import model.Veiculo;
import service.VeiculoService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class TestVeiculoServiceMain {

    public static void main(String[] args) {
        VeiculoService service = new VeiculoService();

        try {
            System.out.println("=== Inserindo veículo ===");
            Veiculo novo = new Veiculo(
                    "Fiesta",
                    "Ford",
                    TipoVeiculo.HATCH,
                    2017,
                    "Branco",
                    4,
                    "XYZ-9876",
                    new BigDecimal("99.90")
            );
            novo = service.criarVeiculo(novo);
            System.out.println("Veículo inserido com ID: " + novo.getId());

            System.out.println("\n=== Listando todos veículos ===");
            List<Veiculo> lista = service.listarVeiculos();
            lista.forEach(System.out::println);

            System.out.println("\n=== Atualizando veículo ===");
            novo.setCor("Preto");
            novo.setValorDiaria(new BigDecimal("120.50"));
            service.atualizarVeiculo(novo);
            System.out.println("Veículo atualizado:");
            System.out.println(service.buscarPorId(novo.getId()));

            System.out.println("\n=== Locando veículo ===");
            service.locarVeiculo(novo.getId());
            System.out.println("Veículo locado:");
            System.out.println(service.buscarPorId(novo.getId()));

            System.out.println("\n=== Devolvendo veículo ===");
            service.devolverVeiculo(novo.getId());
            System.out.println("Veículo devolvido:");
            System.out.println(service.buscarPorId(novo.getId()));

        } catch (SQLException e) {
            System.err.println("Erro de SQL: " + e.getMessage());
            e.printStackTrace();
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.err.println("Erro de lógica: " + e.getMessage());
        }
    }
}
