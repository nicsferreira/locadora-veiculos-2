package dao;

import model.Veiculo;
import java.sql.SQLException;
import java.util.List;

public interface IVeiculoDAO {
    Veiculo inserirVeiculo(Veiculo veiculo) throws SQLException;
    List<Veiculo> getVeiculos() throws SQLException;
    void atualizarVeiculo(Veiculo veiculo) throws SQLException;
    Veiculo getVeiculoPorId(int id) throws SQLException;
}
