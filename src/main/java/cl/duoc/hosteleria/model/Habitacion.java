package cl.duoc.hosteleria.model;

import java.time.LocalDate;

public abstract class Habitacion implements Calculable{
    protected Huesped huesped;
    protected String codigo_habitacion;
    protected int piso;
    protected int cantidad_personas;
    protected double precio_habitacion;
    protected LocalDate fecha_ingreso;
    protected int cant_noches;
    protected String estado_habitacion;

    public Habitacion() {
    }

    public Habitacion(String codigo_habitacion, int piso, int capacidad_personas, double precio_habitacion, LocalDate fecha_ingreso, int cant_noches, String estado_habitacion, Huesped huesped) {
        setHuesped(huesped);
        setCodigo_habitacion(codigo_habitacion);
        setPiso(piso);
        setCantidad_personas(capacidad_personas);
        setPrecio_habitacion(precio_habitacion);
        setFecha_ingreso(fecha_ingreso);
        setCant_noches(cant_noches);
        setEstado_habitacion(estado_habitacion);
    }

    public Huesped getHuesped() {
        return huesped;
    }

    public void setHuesped(Huesped huesped) {
        if (huesped == null) {
            throw new IllegalArgumentException("La habitación debe tener un huésped asignado.");
        }
        this.huesped = huesped;
    }

    public String getCodigo_habitacion() {
        return codigo_habitacion;
    }

    public void setCodigo_habitacion(String codigo_habitacion) {
        if (codigo_habitacion == null) {
            throw new IllegalArgumentException("El código de habitación no puede ser nulo.");
        }
        String codigoLimpio = codigo_habitacion.trim();
        if (codigoLimpio.length() != 4) {
            throw new IllegalArgumentException("El código debe contener 4 caracteres.");
        }
        if (!Character.isLetter(codigoLimpio.charAt(0))) {
            throw new IllegalArgumentException("El primer carácter del código debe ser una letra.");
        }
        this.codigo_habitacion = codigoLimpio;
    }

    public int getPiso() {
        return piso;
    }

    public void setPiso(int piso) {
        if (piso < 1 || piso > 10) {
            throw new IllegalArgumentException("El piso ingresado debe estar dentro del rango (1-10).");
        }
        this.piso = piso;
    }

    public int getCantidad_personas() {
        return cantidad_personas;
    }

    public void setCantidad_personas(int cantidad_personas) {
        if (cantidad_personas < 1 || cantidad_personas > 8) {
            throw new IllegalArgumentException("La cantidad de personas ingresada debe estar entre 1 y 8.");
        }
        this.cantidad_personas = cantidad_personas;
    }

    public double getPrecio_habitacion() {
        return precio_habitacion;
    }

    public void setPrecio_habitacion(double precio_habitacion) {
        if (precio_habitacion <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a $0.");
        }
        this.precio_habitacion = precio_habitacion;
    }

    public LocalDate getFecha_ingreso() {
        return fecha_ingreso;
    }

    public void setFecha_ingreso(LocalDate fecha_ingreso) {
        if (fecha_ingreso == null) {
            throw new IllegalArgumentException("La fecha de ingreso no puede ser nula.");
        }
        //isBefore() evita que el usuario ingrese alguna fecha anterior al dia en que esta.
        if (fecha_ingreso.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de ingreso no puede ser anterior a la fecha actual.");
        }
        this.fecha_ingreso = fecha_ingreso;
    }

    public int getCant_noches() {
        return cant_noches;
    }

    public void setCant_noches(int cant_noches) {
        if (cant_noches<=0){
            throw new IllegalArgumentException("La cantidad de noches ingresadas debe ser mayor a 0");
        }
        this.cant_noches = cant_noches;
    }

    public String getEstado_habitacion() {
        return estado_habitacion;
    }

    public void setEstado_habitacion(String estado_habitacion) {
        if (estado_habitacion==null ||
            !estado_habitacion.equalsIgnoreCase("Disponible") &&
            !estado_habitacion.equalsIgnoreCase("No disponible") &&
            !estado_habitacion.equalsIgnoreCase("En limpieza")){
            throw new IllegalArgumentException("El estado de la habitacion solo puede ser Disponible, No disponible, En limpieza");

        }
        this.estado_habitacion = estado_habitacion;
    }


    public abstract double calcularPrecioFinal();

    @Override
    public String toString() {
        return "Habitacion{" +
                "codigo_habitacion='" + codigo_habitacion + '\'' +
                ", piso=" + piso +
                ", cantidad_personas=" + cantidad_personas +
                ", precio_habitacion=" + precio_habitacion +
                ", fecha_ingreso=" + fecha_ingreso +
                ", cant_noches=" + cant_noches +
                ", estado_habitacion=" + estado_habitacion +
                ", huesped=" + huesped +
                '}';
    }
}
