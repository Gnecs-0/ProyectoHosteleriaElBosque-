package cl.duoc.hosteleria.model;

import java.time.LocalDate;

public class Estandar extends Habitacion{
    private int cantidad_camas;
    private TipoClimatizacion tipo_Climatizacion;

    public Estandar() {
    }

    public Estandar(String codigo_habitacion, int piso, int capacidad_personas, double precio_habitacion, LocalDate fecha_ingreso, int cant_noches, EstadoHabitacion estado_habitacion, int cantidad_camas, TipoClimatizacion tipo_Climatizacion) {
        super(codigo_habitacion, piso, capacidad_personas, precio_habitacion, fecha_ingreso, cant_noches, estado_habitacion);
        setCantidad_camas(cantidad_camas);
        setTipo_Climatizacion(tipo_Climatizacion);
    }

    public int getCantidad_camas() {
        return cantidad_camas;
    }

    public void setCantidad_camas(int cantidad_camas) {
        if (cantidad_camas < 1 || cantidad_camas > 3) {
            throw new IllegalArgumentException("La cantidad de camas debe estar entre 1 y 3");
        }
        this.cantidad_camas = cantidad_camas;
    }

    public TipoClimatizacion getTipo_Climatizacion() {
        return tipo_Climatizacion;
    }

    public void setTipo_Climatizacion(TipoClimatizacion tipo_Climatizacion) {
        if (tipo_Climatizacion == null) {
            throw new IllegalArgumentException("El tipo de climatización no puede ser nulo.");
        }
        this.tipo_Climatizacion = tipo_Climatizacion;
    }

    @Override
    public String toString() {
        return super.toString() + " Estandar{" +
                "cantidad_camas=" + cantidad_camas +
                ", tipo_Climatizacion=" + tipo_Climatizacion +
                '}';
    }

    @Override
    public double calcularPrecioFinal() {
        double totalBase = super.precio_habitacion*super.cant_noches;
        if (this.tipo_Climatizacion == TipoClimatizacion.AIRE_ACONDICIONADO){
            return totalBase + (8000*super.cant_noches);
        }
        if (this.tipo_Climatizacion == TipoClimatizacion.VENTILADOR){
            return totalBase - (5000*super.cant_noches);
        }
        return totalBase;
    }
}
