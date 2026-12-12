package cl.duoc.hosteleria.model;

public enum EstadoHabitacion {
    DISPONIBLE("Disponible"),
    NO_DISPONIBLE("No disponible"),
    EN_LIMPIEZA("En limpieza");
    //El private hace que solo el enun pueda acceder a la variable
    //El final hace que se asigen un valor a la constante y que no se puedea modificar
    private final String descripcion;
    //en los enun los contructore siempre son private para que alguien desde fuera no pueda crea un new EstadoHabitacion
    EstadoHabitacion(String descripcion) {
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
