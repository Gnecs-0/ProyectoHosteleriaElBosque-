package cl.duoc.hosteleria.model;

public enum NivelEquipamientoBasico {
    BASICO("Básico"),
    PREMIUM("Premium");

    private final String descripcion;

    NivelEquipamientoBasico(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
