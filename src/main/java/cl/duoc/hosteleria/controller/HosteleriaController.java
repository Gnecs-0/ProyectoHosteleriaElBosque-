package cl.duoc.hosteleria.controller;

import cl.duoc.hosteleria.model.Estandar;
import cl.duoc.hosteleria.model.Habitacion;
import cl.duoc.hosteleria.model.Huesped;
import cl.duoc.hosteleria.model.Suite;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.shape.Line;

import java.time.LocalDate;

public class HosteleriaController {
    @FXML
    private Label labelTipoHabitacion;
    @FXML
    private Label labelMetrosCuadrados;
    @FXML
    private TextField textfieldMetrosCuadrados;
    @FXML
    private Button buttonRegistrar;
    @FXML
    private Button buttonEliminar;
    @FXML
    private Button ButtonModificar;
    @FXML
    private Button ButtonBuscarHabitacion;
    @FXML
    private TextField textfieldBuscarHabitacion;
    @FXML
    private Button ButtonListarHabitaciones;
    @FXML
    private Label labelMensaje;
    @FXML
    private TableColumn<Habitacion, String> tablecolumnRut;
    @FXML
    private TableColumn<Habitacion, String> tablecolumnNombreCliente;
    @FXML
    private TableColumn<Habitacion, String> tablecolumnpApellido;
    @FXML
    private TableColumn<Habitacion, String> tablecolumnsApellido;
    @FXML
    private TableColumn<Habitacion, Integer> tablecolumnTelefono;
    @FXML
    private TableColumn<Habitacion, String> tablecolumnCodigo;
    @FXML
    private TableColumn<Habitacion, Integer> tablecolumnPiso;
    @FXML
    private TableColumn<Habitacion, Integer> tablecolumnCantidaPersonas;
    @FXML
    private TableColumn<Habitacion, Double> tablecolumnPrecioHabitacion;
    @FXML
    private TableColumn<Habitacion, LocalDate> tablecolumnFechaingreso;
    @FXML
    private TableColumn<Habitacion, Integer> tablecolumnCantidadNoches;
    @FXML
    private TableColumn<Habitacion, String> tablecolumnEstadoHabitacion;
    @FXML
    private TableColumn<Habitacion, String> tablecolumnTipoHabitacion;
    @FXML
    private TableColumn<Habitacion, Integer> tablecolumnCantidadPersonas;
    @FXML
    private TableColumn<Habitacion, String> tablecolumnTipoClimatiacion;
    @FXML
    private TableColumn<Habitacion, Double> tablecolumnMetrosM2;
    @FXML
    private TableColumn<Habitacion, Boolean> tablecolumnPremium;
    @FXML
    private Label labelEquipamientoPremium;
    @FXML
    private CheckBox checkboxPemium;
    @FXML
    private Label labelNombre;
    @FXML
    private Label labelpApellido;
    @FXML
    private TextField textfieldNombre;
    @FXML
    private TextField textfieldpApellido;
    @FXML
    private TextField textfieldsApellido;
    @FXML
    private Label labelsApellido;
    @FXML
    private Label labelTelefono;
    @FXML
    private TextField textfieldTelefono;
    @FXML
    private Line lineLinea;
    @FXML
    private Label labelCodigoHabitacion;
    @FXML
    private TextField textfieldCodigoHabitacion;
    @FXML
    private Label labelPiso;
    @FXML
    private TextField textfieldPiso;
    @FXML
    private Label labelCantidadPersonas;
    @FXML
    private TextField textfieldCantidadPersonas;
    @FXML
    private Label labelPrecioHabitacion;
    @FXML
    private Label labelFechaIngreso;
    @FXML
    private TextField textfieldPrecioHabitacion;
    @FXML
    private Label labelCantidadNoches;
    @FXML
    private TextField textfieldCantidadNoches;
    @FXML
    private Label labelEstadoHabitacion;
    @FXML
    private ComboBox<String> comboboxEstadoHabitacion;
    @FXML
    private DatePicker datepickerFechaIngreso;
    @FXML
    private ComboBox<String> comboboxTipoHabitacion;
    @FXML
    private Line lineLinea2;
    @FXML
    private Label labelCantidadCamas;
    @FXML
    private TextField textfieldCantidadCamas;
    @FXML
    private ComboBox<String> comboboxTipoClimatizacion;
    @FXML
    private Label labelTipoClimatizacion;
    @FXML
    private Line lineLinea11;
    @FXML
    private Label labelRutCliente;
    @FXML
    private TextField textfieldRutCliente;
    @FXML
    private Label labelTitulo;

    public void initialize(){

    }

    public void cargarTabla(){

    }

    public void limpiarFormulario(){

    }

    public void mostrarMensaje(){

    }

    public void registrarHabitacion(){
        try {
            if (textfieldRutCliente.getText().isBlank() || textfieldNombre.getText().isBlank() || textfieldpApellido.getText().isBlank() || textfieldsApellido.getText().isBlank() ||
                textfieldTelefono.getText().isBlank() || textfieldCodigoHabitacion.getText().isBlank() || textfieldPiso.getText().isBlank() || textfieldCantidadPersonas.getText().isBlank() ||
                textfieldPrecioHabitacion.getText().isBlank() || datepickerFechaIngreso.getValue() == null || textfieldCantidadNoches.getText().isBlank() || comboboxEstadoHabitacion.getValue() == null || comboboxTipoHabitacion.getValue() == null){
                labelMensaje.setText("Debe completar todos los campos obligarios");
                return;
            }
            String rut_cliente = textfieldRutCliente.getText().trim();
            String nombre_cliente = textfieldNombre.getText().trim();
            String p_apellido_cliente = textfieldpApellido.getText().trim();
            String s_apellido_cliente = textfieldsApellido.getText().trim();
            int telefono = Integer.parseInt(textfieldTelefono.getText().trim());
            String codigo = textfieldCodigoHabitacion.getText().trim();
            int piso = Integer.parseInt(textfieldPiso.getText().trim());
            int cantidad_personas = Integer.parseInt(textfieldCantidadPersonas.getText().trim());
            double precio_habitacion = Double.parseDouble(textfieldPrecioHabitacion.getText());
            LocalDate fecha_ingreso = datepickerFechaIngreso.getValue();
            int cantidad_noches = Integer.parseInt(textfieldCantidadNoches.getText());
            String estado_habitacion = comboboxEstadoHabitacion.getValue();
            String tipo_habitacion = comboboxTipoHabitacion.getValue();

            Huesped huesped = new Huesped(rut_cliente, nombre_cliente, p_apellido_cliente, s_apellido_cliente, telefono);


            Habitacion habitacion;
            if (tipo_habitacion.equalsIgnoreCase("Estandar")){
                if (textfieldCantidadNoches.getText().isBlank()){
                    labelMensaje.setText("Ingrese cantidad de noches");
                    return;
                }
                if (comboboxTipoClimatizacion.getValue() == null){
                    labelMensaje.setText("Seleccione un tipo de habitacion");
                    return;
                }
                int cantidad_camas = Integer.parseInt(textfieldCantidadCamas.getText());
                String tipo_climatizacion = comboboxTipoClimatizacion.getValue();
                habitacion = new Estandar(codigo, piso, cantidad_personas, precio_habitacion, fecha_ingreso, cantidad_noches, estado_habitacion, cantidad_camas, tipo_climatizacion, huesped);

            } else if (tipo_habitacion.equalsIgnoreCase("Suite")) {
                if (textfieldMetrosCuadrados.getText().isBlank()){
                    labelMensaje.setText("Ingrese metros cuadrados");
                }
                double metros_cuadrados = Double.parseDouble(textfieldMetrosCuadrados.getText());
                boolean esPremium = checkboxPemium.isSelected();
                habitacion = new Suite(codigo, piso, cantidad_personas, precio_habitacion, fecha_ingreso, cantidad_noches, estado_habitacion, metros_cuadrados, esPremium, huesped);

            }else {
                labelMensaje.setText("tipo de habitacion invalida");
            }
            return;

        } catch (NumberFormatException e) {
            labelMensaje.setText("Debe ingresar valores númericos correspondientes");
        }catch (Exception ex){
            labelMensaje.setText(ex.getMessage());

        }

    }

    public void eliminarHabitacion() {

    }

    public void modificarHabitacion() {

    }

    public void buscarHabitacion(ActionEvent actionEvent) {
        
    }

    public void listarHabitaciones(ActionEvent actionEvent) {
        
    }
}
