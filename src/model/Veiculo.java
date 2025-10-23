package model;

import java.math.BigDecimal;
import java.util.Objects;

public class Veiculo {

    private int id;
    private String modelo;
    private String fabricante;
    private TipoVeiculo tipo;
    private int anoModelo;
    private String cor;
    private int numeroPortas;
    private String placa;
    private BigDecimal valorDiaria;
    private boolean disponivel;

    public Veiculo(int id, String modelo, String fabricante, TipoVeiculo tipo,
            int anoModelo, String cor, int numeroPortas, String placa,
            BigDecimal valorDiaria, boolean disponivel) {
        this.id = id;
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.tipo = tipo;
        this.anoModelo = anoModelo;
        this.cor = cor;
        this.numeroPortas = numeroPortas;
        this.placa = placa;
        this.valorDiaria = valorDiaria != null ? valorDiaria : BigDecimal.ZERO;
        this.disponivel = disponivel;
    }

    public Veiculo(String modelo, String fabricante, TipoVeiculo tipo,
            int anoModelo, String cor, int numeroPortas, String placa,
            BigDecimal valorDiaria) {
        this(0, modelo, fabricante, tipo, anoModelo, cor, numeroPortas, placa, valorDiaria, true);
    }

    public Veiculo() {
        this.valorDiaria = BigDecimal.ZERO;
        this.disponivel = true;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public TipoVeiculo getTipo() {
        return tipo;
    }

    public void setTipo(TipoVeiculo tipo) {
        this.tipo = tipo;
    }

    public int getAnoModelo() {
        return anoModelo;
    }

    public void setAnoModelo(int anoModelo) {
        this.anoModelo = anoModelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getNumeroPortas() {
        return numeroPortas;
    }

    public void setNumeroPortas(int numeroPortas) {
        this.numeroPortas = numeroPortas;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public BigDecimal getValorDiaria() {
        return valorDiaria;
    }

    public void setValorDiaria(BigDecimal valorDiaria) {
        this.valorDiaria = valorDiaria != null ? valorDiaria : BigDecimal.ZERO;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Veiculo)) {
            return false;
        }
        Veiculo veiculo = (Veiculo) o;
        return id == veiculo.id && Objects.equals(placa, veiculo.placa);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, placa);
    }

    @Override
    public String toString() {
        return "Veiculo{"
                + "id=" + id
                + ", modelo='" + modelo + '\''
                + ", fabricante='" + fabricante + '\''
                + ", tipo=" + tipo
                + ", anoModelo=" + anoModelo
                + ", cor='" + cor + '\''
                + ", numeroPortas=" + numeroPortas
                + ", placa='" + placa + '\''
                + ", valorDiaria=" + valorDiaria
                + ", disponivel=" + disponivel
                + '}';
    }

    public BigDecimal calcularValorLocacao(int dias) {
        if (dias <= 0) {
            throw new IllegalArgumentException("O número de dias deve ser maior que zero.");
        }
        return valorDiaria.multiply(BigDecimal.valueOf(dias));
    }

    public boolean validarPlaca() {
        if (placa == null) {
            return false;
        }
        return placa.matches("[A-Z]{3}-\\d{4}");
    }

}
