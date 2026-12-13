package cl.duoc.hosteleria.model;

import java.time.LocalDate;

public class Suite extends  Habitacion{
    private double metros_cuadrados;
    private boolean esPremium;

    public Suite() {
    }

    public Suite(String codigo_habitacion, int piso, int capacidad_personas, double precio_habitacion, LocalDate fecha_ingreso, int cant_noches, String estado_habitacion, double metros_cuadrados, boolean esPremium, Huesped huesped) {
        super(codigo_habitacion, piso, capacidad_personas, precio_habitacion, fecha_ingreso, cant_noches, estado_habitacion, huesped);
        setMetros_cuadrados(metros_cuadrados);
        setEsPremium(esPremium);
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

    public boolean isEsPremium() {
        return esPremium;
    }

    public void setEsPremium(boolean esPremium) {
        this.esPremium = esPremium;
    }

    @Override
    public String toString() {
        return super.toString() + " Suite{" +
                "metros_cuadrados=" + metros_cuadrados +
                ", esPremium=" + esPremium +
                '}';
    }

    @Override
    public double calcularPrecioFinal() {
        double totalBase = super.precio_habitacion*super.cant_noches;
        if (this.esPremium){
            return totalBase + (18000*super.cant_noches);
        }else {
            return totalBase;
        }
    }
}
