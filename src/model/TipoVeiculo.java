package model;

import java.util.HashMap;
import java.util.Map;

public enum TipoVeiculo {
    MOTOCICLETA("Motocicleta"),
    CARRO_PASSEIO("Carro-Passeio"),
    CARRO_ESPORTE("Carro-Esporte"),
    CARRO_UTILITARIO("Carro-Utilitário"),
    SEDAN("Sedan"),
    HATCH("Hatch"),
    SUV("SUV"),
    UTILITARIO("Utilitário"),
    PICAPE("Picape"),
    ESPECIAL("Especial");

    private final String label;
    private static final Map<String, TipoVeiculo> LABEL_MAP = new HashMap<>();

    static {
        for (TipoVeiculo t : values()) {
            LABEL_MAP.put(normalize(t.label), t);
            LABEL_MAP.put(normalize(t.name()), t); // aceita nome do enum também
        }
        LABEL_MAP.put(normalize("Carro Passeio"), CARRO_PASSEIO);
        LABEL_MAP.put(normalize("Carro Utilitario"), CARRO_UTILITARIO);
        LABEL_MAP.put(normalize("Carro-Utilitario"), CARRO_UTILITARIO);
        LABEL_MAP.put(normalize("Carro-Passeio"), CARRO_PASSEIO);
        LABEL_MAP.put(normalize("Motocicletta"), MOTOCICLETA);
    }

    TipoVeiculo(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }

    private static String normalize(String s) {
        if (s == null) return "";
        String lower = s.toLowerCase();
        lower = lower.replaceAll("[^a-z0-9]", "");
        return lower;
    }

    public static TipoVeiculo fromLabel(String text) {
        if (text == null) return ESPECIAL;
        TipoVeiculo t = LABEL_MAP.get(normalize(text));
        return t != null ? t : ESPECIAL;
    }
}
