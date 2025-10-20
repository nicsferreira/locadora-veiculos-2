package dao;

import model.Conexao;
import model.TipoVeiculo;
import model.Veiculo;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VeiculoDAO implements IVeiculoDAO {

    @Override
    public Veiculo inserirVeiculo(Veiculo veiculo) throws SQLException {
        String sql = "INSERT INTO veiculo (modelo, fabricante, tipo, ano_modelo, cor, numero_portas, placa, valor_diaria, disponivel) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, veiculo.getModelo());
            stmt.setString(2, veiculo.getFabricante());
            stmt.setString(3, veiculo.getTipo() != null ? veiculo.getTipo().name() : null);
            stmt.setInt(4, veiculo.getAnoModelo());
            stmt.setString(5, veiculo.getCor());
            stmt.setInt(6, veiculo.getNumeroPortas());
            stmt.setString(7, veiculo.getPlaca());
            stmt.setBigDecimal(8, veiculo.getValorDiaria());
            stmt.setBoolean(9, veiculo.isDisponivel());

            int afetadas = stmt.executeUpdate();
            if (afetadas == 0) {
                throw new SQLException("Inserção falhou, nenhuma linha afetada.");
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    veiculo.setId(generatedKeys.getInt(1));
                }
            }
            return veiculo;
        }
    }

    @Override
    public List<Veiculo> getVeiculos() throws SQLException {
        List<Veiculo> lista = new ArrayList<>();
        String sql = "SELECT * FROM veiculo";

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Veiculo v = mapResultSetToVeiculo(rs);
                lista.add(v);
            }
        }
        return lista;
    }

    @Override
    public void atualizarVeiculo(Veiculo veiculo) throws SQLException {
        String sql = "UPDATE veiculo SET modelo=?, fabricante=?, tipo=?, ano_modelo=?, cor=?, numero_portas=?, placa=?, valor_diaria=?, disponivel=? WHERE id=?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, veiculo.getModelo());
            stmt.setString(2, veiculo.getFabricante());
            stmt.setString(3, veiculo.getTipo() != null ? veiculo.getTipo().name() : null);
            stmt.setInt(4, veiculo.getAnoModelo());
            stmt.setString(5, veiculo.getCor());
            stmt.setInt(6, veiculo.getNumeroPortas());
            stmt.setString(7, veiculo.getPlaca());
            stmt.setBigDecimal(8, veiculo.getValorDiaria());
            stmt.setBoolean(9, veiculo.isDisponivel());
            stmt.setInt(10, veiculo.getId());

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas == 0) {
                throw new SQLException("Atualização falhou, nenhum registro foi atualizado.");
            }
        }
    }

    @Override
    public Veiculo getVeiculoPorId(int id) throws SQLException {
        String sql = "SELECT * FROM veiculo WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToVeiculo(rs);
                }
            }
        }
        return null;
    }

    private Veiculo mapResultSetToVeiculo(ResultSet rs) throws SQLException {
        Veiculo v = new Veiculo();
        v.setId(rs.getInt("id"));
        v.setModelo(rs.getString("modelo"));
        v.setFabricante(rs.getString("fabricante"));

        String tipoStr = rs.getString("tipo");
        if (tipoStr != null) {
            try {
                v.setTipo(TipoVeiculo.valueOf(tipoStr));
            } catch (IllegalArgumentException ex) {
                v.setTipo(TipoVeiculo.ESPECIAL);
            }
        } else {
            v.setTipo(null);
        }

        v.setAnoModelo(rs.getInt("ano_modelo"));
        v.setCor(rs.getString("cor"));
        v.setNumeroPortas(rs.getInt("numero_portas"));
        v.setPlaca(rs.getString("placa"));
        v.setValorDiaria(rs.getBigDecimal("valor_diaria"));
        v.setDisponivel(rs.getBoolean("disponivel"));
        return v;
    }
}
