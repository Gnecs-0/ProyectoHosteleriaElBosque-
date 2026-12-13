package cl.duoc.hosteleria.model;

public class Huesped {
    private String rut_huesped;
    private String nombre_Huesped;
    private String p_apellido_huesped;
    private String s_apellido_huesped;
    private int telefono;

    public Huesped() {
    }

    public Huesped(String rut_cliente, String nombre_Cliente, String p_apellido_cliente, String s_apellido_cliente, int telefono) {
        setRut_huesped(rut_cliente);
        setNombre_Huesped(nombre_Cliente);
        setP_apellido_huesped(p_apellido_cliente);
        setS_apellido_huesped(s_apellido_cliente);
        setTelefono(telefono);
    }

    public String getRut_huesped() {
        return rut_huesped;
    }

    public void setRut_huesped(String rut_huesped) {
        if (rut_huesped == null || rut_huesped.isBlank()) {
            throw new IllegalArgumentException("El rut no puede estar vacío");
        }
        String rutLimpio = rut_huesped.trim();
        if (!rutLimpio.matches("^\\d{7,8}-[\\dkK]$")) {
            throw new IllegalArgumentException("El RUT debe tener formato XXXXXXXX-X o XXXXXXX-X (sin puntos y con guion).");
        }
        this.rut_huesped = rutLimpio.toUpperCase();
    }

    public String getNombre_Huesped() {
        return nombre_Huesped;
    }

    public void setNombre_Huesped(String nombre_Huesped) {
        if (nombre_Huesped == null || nombre_Huesped.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre_Huesped = nombre_Huesped.trim();
    }

    public String getP_apellido_huesped() {
        return p_apellido_huesped;
    }

    public void setP_apellido_huesped(String p_apellido_huesped) {
        if (p_apellido_huesped == null || p_apellido_huesped.isBlank()){
            throw new IllegalArgumentException("El primer apellido no puede estar vacío");
        }
        this.p_apellido_huesped = p_apellido_huesped.trim();
    }

    public String getS_apellido_huesped() {
        return s_apellido_huesped;
    }

    public void setS_apellido_huesped(String s_apellido_huesped) {
        if (s_apellido_huesped == null || s_apellido_huesped.isBlank()){
            throw new IllegalArgumentException("El segundo apellido no puede estar vacío");
        }
        this.s_apellido_huesped = s_apellido_huesped.trim();
    }


    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        if (telefono < 100_000_000 || telefono > 999_999_999) {
            throw new IllegalArgumentException("El número ingresado debe tener 9 dígitos positivos.");
        }
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Huesped{" +
                "rut_huesped='" + rut_huesped + '\'' +
                ", nombre='" + nombre_Huesped + '\'' +
                ", p_apellido='" + p_apellido_huesped + '\'' +
                ", s_apellido_huesped='" + s_apellido_huesped + '\'' +
                ", telefono=" + telefono +
                '}';
    }
}
