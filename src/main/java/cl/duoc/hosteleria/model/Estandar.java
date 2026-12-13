package cl.duoc.hosteleria.model;

import java.time.LocalDate;

public class Estandar extends Habitacion{
    private int cantidad_camas;
    private String tipo_Climatizacion;

    public Estandar() {
    }

    public Estandar(String codigo_habitacion, int piso, int capacidad_personas, double precio_habitacion, LocalDate fecha_ingreso, int cant_noches, String estado_habitacion, int cantidad_camas, String tipo_Climatizacion, Huesped huesped) {
        super(codigo_habitacion, piso, capacidad_personas, precio_habitacion, fecha_ingreso, cant_noches, estado_habitacion, huesped);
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

    public String getTipo_Climatizacion() {
        return tipo_Climatizacion;
    }

    public void setTipo_Climatizacion(String tipo_Climatizacion) {
        if (tipo_Climatizacion==null ||
            !tipo_Climatizacion.equalsIgnoreCase("ventilador") &&
            !tipo_Climatizacion.equalsIgnoreCase("aire acondicionado") &&
            !tipo_Climatizacion.equalsIgnoreCase("calefacción") && !tipo_Climatizacion.equalsIgnoreCase("calefaccion")) {
            throw new IllegalArgumentException("El tipo de climatizacion debe ser uno de los siguientes: ventilador, aire acondicionado o calefacción");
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
        if (this.tipo_Climatizacion.equalsIgnoreCase("aire acondicionado")){
            return totalBase + (8000*super.cant_noches);
        }
        if (this.tipo_Climatizacion.equalsIgnoreCase("ventilador")){
            return totalBase - (5000*super.cant_noches);
        }
        return totalBase;
    }
}
