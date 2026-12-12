package cl.duoc.hosteleria.controller;

import cl.duoc.hosteleria.model.Habitacion;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.shape.Line;

import java.time.LocalDate;

public class HosteleriaController {
    public Button buttonRegistrar;
    public Button buttonEliminar;
    public Button ButtonModificar;
    public Button ButtonBuscarHabitacion;
    public TextField textfieldBuscarHabitacion;
    public Button ButtonListarHabitaciones;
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
    private Label labelCapacidadPersonas;
    @FXML
    private TextField textfieldCapacidadPersonas;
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
    private Label labelEstadoHabitacion1;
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
    private Label labelCantidadCamas1;
    @FXML
    private Label labelCantidadCamas11;
    @FXML
    private TextField textfieldCantidadCamas1;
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
