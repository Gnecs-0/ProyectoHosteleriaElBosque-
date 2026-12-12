package cl.duoc.hosteleria.model;

public class Huesped {
    private String rut_cliente;
    private String nombre_Cliente;
    private String p_apellido_cliente;
    private String s_apellido_cliente;
    private int telefono;

    public Huesped() {
    }

    public Huesped(String rut_cliente, String nombre_Cliente, String p_apellido_cliente, String s_apellido_cliente, int telefono) {
        setRut_cliente(rut_cliente);
        setNombre_Cliente(nombre_Cliente);
        setP_apellido_cliente(p_apellido_cliente);
        setS_apellido_cliente(s_apellido_cliente);
        setTelefono(telefono);
    }

    public String getRut_cliente() {
        return rut_cliente;
    }

    public void setRut_cliente(String rut_cliente) {
        if (rut_cliente == null || rut_cliente.isBlank()) {
            throw new IllegalArgumentException("El rut no puede estar vacío");
        }
        String rutLimpio = rut_cliente.trim();
        if (!rutLimpio.matches("^\\d{7,8}-[\\dkK]$")) {
            throw new IllegalArgumentException("El RUT debe tener formato XXXXXXXX-X o XXXXXXX-X (sin puntos y con guion).");
        }
        this.rut_cliente = rutLimpio.toUpperCase();
    }

    public String getNombre_Cliente() {
        return nombre_Cliente;
    }

    public void setNombre_Cliente(String nombre_Cliente) {
        if (nombre_Cliente == null || nombre_Cliente.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre_Cliente = nombre_Cliente.trim();
    }

    public String getP_apellido_cliente() {
        return p_apellido_cliente;
    }

    public void setP_apellido_cliente(String p_apellido_cliente) {
        if (p_apellido_cliente == null || p_apellido_cliente.isBlank()){
            throw new IllegalArgumentException("El primer apellido no puede estar vacío");
        }
        this.p_apellido_cliente = p_apellido_cliente.trim();
    }

    public String getS_apellido_cliente() {
        return s_apellido_cliente;
    }

    public void setS_apellido_cliente(String s_apellido_cliente) {
        if (s_apellido_cliente == null || s_apellido_cliente.isBlank()){
            throw new IllegalArgumentException("El segundo apellido no puede estar vacío");
        }
        this.s_apellido_cliente = s_apellido_cliente.trim();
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
                "rut_cliente='" + rut_cliente + '\'' +
                ", nombre='" + nombre_Cliente + '\'' +
                ", p_apellido='" + p_apellido_cliente + '\'' +
                ", s_apellido_cliente='" + s_apellido_cliente + '\'' +
                ", telefono=" + telefono +
                '}';
    }
}
