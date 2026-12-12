package cl.duoc.hosteleria.model;

import java.time.LocalDate;

public class Suite extends  Habitacion{
    private double metros_cuadrados;
    private NivelEquipamientoBasico nivel_Equipamiento;

    public Suite() {
    }

    public Suite(String codigo_habitacion, int piso, int capacidad_personas, double precio_habitacion, LocalDate fecha_ingreso, int cant_noches, EstadoHabitacion estado_habitacion, double metros_cuadrados, NivelEquipamientoBasico nivel_Equipamiento) {
        super(codigo_habitacion, piso, capacidad_personas, precio_habitacion, fecha_ingreso, cant_noches, estado_habitacion);
        setMetros_cuadrados(metros_cuadrados);
        setNivel_Equipamiento(nivel_Equipamiento);
    }

    public double getMetros_cuadrados() {
        return metros_cuadrados;
    }

    public void setMetros_cuadrados(double metros_cuadrados) {
        if (metros_cuadrados<20 || metros_cuadrados>150){
            throw new IllegalArgumentException("El rango de los m2 debe estar entre 20m2 a 150m2");
        }
        this.metros_cuadrados = metros_cuadrados;
    }

    public NivelEquipamientoBasico getNivel_Equipamiento() {
        return nivel_Equipamiento;
    }

    public void setNivel_Equipamiento(NivelEquipamientoBasico nivel_Equipamiento) {
        if (nivel_Equipamiento == null) {
            throw new IllegalArgumentException("El nivel de equipamiento no puede ser nulo.");
        }
        this.nivel_Equipamiento = nivel_Equipamiento;
    }

    @Override
    public String toString() {
        return super.toString() + " Suite{" +
                "metros_cuadrados=" + metros_cuadrados +
                ", nivel_Equipamiento=" + nivel_Equipamiento +
                '}';
    }

    @Override
    public double calcularPrecioFinal() {
        double totalBase = super.precio_habitacion*super.cant_noches;
        if (this.nivel_Equipamiento == NivelEquipamientoBasico.PREMIUM){
            return totalBase + (18000*super.cant_noches);
        }
        return totalBase;
    }
}
