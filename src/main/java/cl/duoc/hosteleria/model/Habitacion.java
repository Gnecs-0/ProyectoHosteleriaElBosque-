package cl.duoc.hosteleria.model;

import java.time.LocalDate;

public abstract class Habitacion {
    protected String codigo_habitacion;
    protected int piso;
    protected int capacidad_personas;
    protected double precio_habitacion;
    protected LocalDate fecha_ingreso;
    protected LocalDate fecha_salida;
    protected boolean estado_habitacion;

    public Habitacion() {
    }

    public Habitacion(String codigo_habitacion, int piso, int capacidad_personas, double precio_habitacion, LocalDate fecha_ingreso, LocalDate fecha_salida, boolean estado_habitacion) {
        setCodigo_habitacion(codigo_habitacion);
        setPiso(piso);
        setCapacidad_personas(capacidad_personas);
        setPrecio_habitacion(precio_habitacion);
        setFecha_ingreso(fecha_ingreso);
        setFecha_salida(fecha_salida);
        setEstado_habitacion(estado_habitacion);
    }

    public String getCodigo_habitacion() {
        return codigo_habitacion;
    }

    public void setCodigo_habitacion(String codigo_habitacion) {
        if (codigo_habitacion.trim().length()!= 4){
            throw new IllegalArgumentException("El código debe contener 4 digitos ");
        }
        if (!Character.isLetter(codigo_habitacion.charAt(0))) {
            throw new IllegalArgumentException("El primer carácter del código debe ser una letra.");
        }
        this.codigo_habitacion = codigo_habitacion;
    }

    public int getPiso() {
        return piso;
    }

    public void setPiso(int piso) {
        if (piso<1 || piso>10){
            throw new IllegalArgumentException("El piso ingresado debe estar dentro del rango(1-10)");
        }
        this.piso = piso;
    }

    public int getCapacidad_personas() {
        return capacidad_personas;
    }

    public void setCapacidad_personas(int capacidad_personas) {
        if (capacidad_personas<1 || capacidad_personas>8){
            throw new IllegalArgumentException("La cantidad de personas ingresas debe estar entre 1 y 8");
        }
        this.capacidad_personas = capacidad_personas;
    }

    public double getPrecio_habitacion() {
        return precio_habitacion;
    }

    public void setPrecio_habitacion(double precio_habitacion) {
        if (precio_habitacion<0){
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        }
        this.precio_habitacion = precio_habitacion;
    }

    public LocalDate getFecha_ingreso() {
        return fecha_ingreso;
    }

    public void setFecha_ingreso(LocalDate fecha_ingreso) {
        if (fecha_ingreso.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de ingreso no puede ser anterior a la fecha actual.");
        }
        this.fecha_ingreso = fecha_ingreso;
    }

    public LocalDate getFecha_salida() {
        return fecha_salida;
    }

    public void setFecha_salida(LocalDate fecha_salida) {
        if (fecha_salida.isAfter(this.fecha_ingreso)){
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la fecha de ingreso.");
        }
        this.fecha_salida = fecha_salida;
    }

    public boolean isEstado_habitacion() {
        return estado_habitacion;
    }

    public void setEstado_habitacion(boolean estado_habitacion) {
        this.estado_habitacion = estado_habitacion;
    }

    public abstract double calcularPrecioFinal();

    @Override
    public String toString() {
        return "Habitacion{" +
                "codigo_habitacion='" + codigo_habitacion + '\'' +
                ", piso=" + piso +
                ", capacidad_personas=" + capacidad_personas +
                ", precio_habitacion=" + precio_habitacion +
                ", fecha_ingreso=" + fecha_ingreso +
                ", fecha_salida=" + fecha_salida +
                ", estado_habitacion=" + estado_habitacion +
                '}';
    }
}
