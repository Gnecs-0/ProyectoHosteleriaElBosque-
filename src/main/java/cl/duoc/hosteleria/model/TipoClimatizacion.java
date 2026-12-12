package cl.duoc.hosteleria.model;

public enum TipoClimatizacion {
    VENTILADOR("Ventilador"),
    AIRE_ACONDICIONADO("Aire acondicionado"),
    CALEFACCION("Calefacción");

    private final String descripcion;

    TipoClimatizacion(String descripcion) {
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
