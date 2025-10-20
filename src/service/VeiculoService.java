package service;

import dao.IVeiculoDAO;
import dao.VeiculoDAO;
import model.Veiculo;

import java.sql.SQLException;
import java.util.List;

public class VeiculoService {

    private final IVeiculoDAO veiculoDAO;

    public VeiculoService() {
        this.veiculoDAO = new VeiculoDAO();
    }

    public VeiculoService(IVeiculoDAO veiculoDAO) {
        this.veiculoDAO = veiculoDAO;
    }

    public Veiculo criarVeiculo(Veiculo v) throws SQLException {
        if (v.getPlaca() == null || v.getPlaca().isBlank()) {
            throw new IllegalArgumentException("Placa é obrigatória");
        }
        if (v.getValorDiaria() == null || v.getValorDiaria().doubleValue() <= 0) {
            throw new IllegalArgumentException("Valor da diária deve ser maior que zero");
        }
        return veiculoDAO.inserirVeiculo(v);
    }

    public List<Veiculo> listarVeiculos() throws SQLException {
        return veiculoDAO.getVeiculos();
    }

    public void atualizarVeiculo(Veiculo v) throws SQLException {
        veiculoDAO.atualizarVeiculo(v);
    }

    public Veiculo buscarPorId(int id) throws SQLException {
        return veiculoDAO.getVeiculoPorId(id);
    }

    public void locarVeiculo(int id) throws SQLException {
        Veiculo v = veiculoDAO.getVeiculoPorId(id);
        if (v == null) throw new IllegalStateException("Veículo não encontrado");
        if (!v.isDisponivel()) throw new IllegalStateException("Veículo não está disponível");
        v.setDisponivel(false);
        veiculoDAO.atualizarVeiculo(v);
    }

    public void devolverVeiculo(int id) throws SQLException {
        Veiculo v = veiculoDAO.getVeiculoPorId(id);
        if (v == null) throw new IllegalStateException("Veículo não encontrado");
        v.setDisponivel(true);
        veiculoDAO.atualizarVeiculo(v);
    }
}
