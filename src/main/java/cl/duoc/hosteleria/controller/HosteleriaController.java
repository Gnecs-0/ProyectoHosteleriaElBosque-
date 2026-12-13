package cl.duoc.hosteleria.controller;

import cl.duoc.hosteleria.model.Estandar;
import cl.duoc.hosteleria.model.Habitacion;
import cl.duoc.hosteleria.model.Huesped;
import cl.duoc.hosteleria.model.Suite;
import cl.duoc.hosteleria.repository.HabitacionRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.shape.Line;

import java.time.LocalDate;

public class HosteleriaController {
    @FXML
    private TableColumn<Habitacion, Integer> tablecolumnCantidadCamas;
    @FXML
    private TableView<Habitacion> tableviewHabitacion;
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
    private TableColumn<Habitacion, String> tablecolumnNombreHuesped;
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
    private TextField textfieldRutHuesped;
    @FXML
    private Label labelTitulo;

    public void initialize(){
        cargarTabla();
        comboboxTipoClimatizacion.getItems().addAll("Ventilador", "Aire acondicionado", "Calefacción");
        comboboxTipoHabitacion.getItems().addAll("Estandar", "Suite");
        comboboxEstadoHabitacion.getItems().addAll("Disponible", "No disponible", "En limpieza");
        labelCantidadCamas.setDisable(true);
        textfieldCantidadCamas.setDisable(true);
        labelTipoClimatizacion.setDisable(true);
        comboboxTipoClimatizacion.setDisable(true);
        labelMetrosCuadrados.setDisable(true);
        textfieldMetrosCuadrados.setDisable(true);
        labelEquipamientoPremium.setDisable(true);
        checkboxPemium.setDisable(true);
        comboboxTipoHabitacion.setOnAction(event -> {
            String tipo_habitacion = comboboxTipoHabitacion.getValue();
            labelCantidadCamas.setDisable(true);
            textfieldCantidadCamas.setDisable(true);
            labelTipoClimatizacion.setDisable(true);
            comboboxTipoClimatizacion.setDisable(true);
            labelMetrosCuadrados.setDisable(true);
            textfieldMetrosCuadrados.setDisable(true);
            labelEquipamientoPremium.setDisable(true);
            checkboxPemium.setDisable(true);
            if ("Estandar".equalsIgnoreCase(tipo_habitacion)){
                labelCantidadCamas.setDisable(false);
                textfieldCantidadCamas.setDisable(false);
                labelTipoClimatizacion.setDisable(false);
                comboboxTipoClimatizacion.setDisable(false);
            } else if ("Suite".equalsIgnoreCase(tipo_habitacion)) {
                labelMetrosCuadrados.setDisable(false);
                textfieldMetrosCuadrados.setDisable(false);
                labelEquipamientoPremium.setDisable(false);
                checkboxPemium.setDisable(false);
            }

        });
    }

    public void cargarTabla(){
        try {
            tablecolumnRut.setCellValueFactory(new PropertyValueFactory<>("rut_cliente"));
            tablecolumnNombreHuesped.setCellValueFactory(new PropertyValueFactory<>("nombre_cliente"));
            tablecolumnpApellido.setCellValueFactory(new  PropertyValueFactory<>("p_apellido_cliente"));
            tablecolumnsApellido.setCellValueFactory(new PropertyValueFactory<>("s_apellido_cliente"));
            tablecolumnTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
            tablecolumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
            tablecolumnPiso.setCellValueFactory(new PropertyValueFactory<>("piso"));
            tablecolumnCantidaPersonas.setCellValueFactory(new PropertyValueFactory<>("cantidad_personas"));
            tablecolumnPrecioHabitacion.setCellValueFactory(new PropertyValueFactory<>("totalBase"));
            tablecolumnFechaingreso.setCellValueFactory(new PropertyValueFactory<>("fecha_ingreso"));
            tablecolumnCantidadNoches.setCellValueFactory(new PropertyValueFactory<>("cantidad_noches"));
            tablecolumnTipoHabitacion.setCellValueFactory(new PropertyValueFactory<>("tipo_habitacion"));
            tablecolumnCantidadCamas.setCellValueFactory(new PropertyValueFactory<>("cantidad_camas"));
            tablecolumnTipoClimatiacion.setCellValueFactory(new PropertyValueFactory<>("tipo_climatizacion"));
            tablecolumnMetrosM2.setCellValueFactory(new PropertyValueFactory<>("metros_cuadrados"));
            tablecolumnPremium.setCellValueFactory(new PropertyValueFactory<>("esPremium"));

            ObservableList<Habitacion> data = FXCollections.observableArrayList(new HabitacionRepository());
            tableviewHabitacion.setItems(data);
        }catch (Exception ex){
            mostrarMensaje(ex.getMessage());
        }

    }

    public void limpiarFormulario(){
        textfieldRutHuesped.clear();
        textfieldNombre.clear();
        textfieldpApellido.clear();
        textfieldsApellido.clear();
        textfieldTelefono.clear();
        textfieldCodigoHabitacion.clear();
        textfieldPiso.clear();
        textfieldCantidadCamas.clear();
        textfieldPrecioHabitacion.clear();
        datepickerFechaIngreso.setValue(null);
        textfieldCantidadNoches.clear();
        comboboxEstadoHabitacion.getSelectionModel().clearSelection();
        comboboxTipoHabitacion.getSelectionModel().clearSelection();
        textfieldCantidadCamas.clear();
        comboboxTipoClimatizacion.getSelectionModel().clearSelection();
        textfieldMetrosCuadrados.clear();
        checkboxPemium.setSelected(false);
        labelMensaje.setText("");
        textfieldBuscarHabitacion.clear();


    }

    public void mostrarMensaje(String mensaje){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();

    }

    public void registrarHabitacion(){
        try {
            if (textfieldRutHuesped.getText().isBlank() || textfieldNombre.getText().isBlank() || textfieldpApellido.getText().isBlank() || textfieldsApellido.getText().isBlank() ||
                textfieldTelefono.getText().isBlank() || textfieldCodigoHabitacion.getText().isBlank() || textfieldPiso.getText().isBlank() || textfieldCantidadPersonas.getText().isBlank() ||
                textfieldPrecioHabitacion.getText().isBlank() || datepickerFechaIngreso.getValue() == null || textfieldCantidadNoches.getText().isBlank() || comboboxEstadoHabitacion.getValue() == null || comboboxTipoHabitacion.getValue() == null){
                labelMensaje.setText("Debe completar todos los campos obligatorios");
                return;
            }
            String rut_huesped = textfieldRutHuesped.getText().trim();
            String nombre_cliente = textfieldNombre.getText().trim();
            String p_apellido_huesped = textfieldpApellido.getText().trim();
            String s_apellido_huesped = textfieldsApellido.getText().trim();
            int telefono = Integer.parseInt(textfieldTelefono.getText().trim());
            String codigo = textfieldCodigoHabitacion.getText().trim();
            int piso = Integer.parseInt(textfieldPiso.getText().trim());
            int cantidad_personas = Integer.parseInt(textfieldCantidadPersonas.getText().trim());
            double precio_habitacion = Double.parseDouble(textfieldPrecioHabitacion.getText());
            LocalDate fecha_ingreso = datepickerFechaIngreso.getValue();
            int cantidad_noches = Integer.parseInt(textfieldCantidadNoches.getText());
            String estado_habitacion = comboboxEstadoHabitacion.getValue();
            String tipo_habitacion = comboboxTipoHabitacion.getValue();

            Huesped huesped = new Huesped(rut_huesped, nombre_cliente, p_apellido_huesped, s_apellido_huesped, telefono);


            Habitacion habitacion;
            if (tipo_habitacion.equalsIgnoreCase("Estandar")){
                if (textfieldCantidadNoches.getText().isBlank()){
                    labelMensaje.setText("Ingrese cantidad de noches");
                    return;
                }
                if (comboboxTipoClimatizacion.getValue() == null){
                    labelMensaje.setText("Seleccione un tipo de habitación");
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
                labelMensaje.setText("tipo de habitación invalida");
            }
            return;

        } catch (NumberFormatException e) {
            labelMensaje.setText("Debe ingresar valores numéricos correspondientes");
        }catch (Exception ex){
            labelMensaje.setText(ex.getMessage());

        }

    }

    public void modificarHabitacion() {
        try {
            if (textfieldRutHuesped.getText().isBlank() || textfieldNombre.getText().isBlank() || textfieldpApellido.getText().isBlank() || textfieldsApellido.getText().isBlank() ||
                    textfieldTelefono.getText().isBlank() || textfieldCodigoHabitacion.getText().isBlank() || textfieldPiso.getText().isBlank() || textfieldCantidadPersonas.getText().isBlank() ||
                    textfieldPrecioHabitacion.getText().isBlank() || datepickerFechaIngreso.getValue() == null || textfieldCantidadNoches.getText().isBlank() || comboboxEstadoHabitacion.getValue() == null || comboboxTipoHabitacion.getValue() == null){
                labelMensaje.setText("Seleccione una habitación y complete los campos");
                return;
            }
            String rut_cliente = textfieldRutHuesped.getText().trim();
            String nombre_cliente = textfieldNombre.getText().trim();
            String p_apellido_cliente = textfieldpApellido.getText().trim();
            String s_apellido_cliente = textfieldsApellido.getText().trim();
            int telefono = Integer.parseInt(textfieldTelefono.getText().trim());
            String codigo_habitacion = textfieldCodigoHabitacion.getText().trim();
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
                    labelMensaje.setText("Seleccione un tipo de habitación");
                    return;
                }
                int cantidad_camas = Integer.parseInt(textfieldCantidadCamas.getText());
                String tipo_climatizacion = comboboxTipoClimatizacion.getValue();
                habitacion = new Estandar(codigo_habitacion, piso, cantidad_personas, precio_habitacion, fecha_ingreso, cantidad_noches, estado_habitacion, cantidad_camas, tipo_climatizacion, huesped);

            } else if (tipo_habitacion.equalsIgnoreCase("Suite")) {
                if (textfieldMetrosCuadrados.getText().isBlank()){
                    labelMensaje.setText("Ingrese metros cuadrados");
                }
                double metros_cuadrados = Double.parseDouble(textfieldMetrosCuadrados.getText());
                boolean esPremium = checkboxPemium.isSelected();
                habitacion = new Suite(codigo_habitacion, piso, cantidad_personas, precio_habitacion, fecha_ingreso, cantidad_noches, estado_habitacion, metros_cuadrados, esPremium, huesped);

            }else {
                labelMensaje.setText("tipo de habitación invalida");
                return;
            }
            boolean resp = new HabitacionRepository().AgregarHabitacion(habitacion);
            if (resp) {
                mostrarMensaje("Habitación Registrada");
                limpiarFormulario();
                cargarTabla();
            }else {
                mostrarMensaje("Habitacion no registrada");
            }
        } catch (NumberFormatException e) {
            labelMensaje.setText("Debe ingresar valores numéricos correspondientes");
        }catch (Exception ex){
            labelMensaje.setText(ex.getMessage());

        }

    }

    public void eliminarHabitacion() {
        try {
            if (textfieldCodigoHabitacion.getText().isBlank()){
                labelMensaje.setText("Seleccione una habitación para eliminar");
                return;
            }
            String codigo_habitacion = tableviewHabitacion.getSelectionModel().getSelectedItem().getCodigo_habitacion();

            if (codigo_habitacion == null || codigo_habitacion.isEmpty()){
                labelMensaje.setText("Código habitación invalido");
                return;
            }
            boolean resp


        } catch (NumberFormatException e) {
            labelMensaje.setText("Debe ingresar valores numéricos correspondientes");
        }catch (Exception ex){
            labelMensaje.setText(ex.getMessage());

        }

    }

    public void buscarHabitacion(ActionEvent actionEvent) {
        try {
            if (textfieldBuscarHabitacion.getText().isBlank()){
                labelMensaje.setText("Debe ingresar un código de habitación para buscar");
            }
            String codigo_habitacion = textfieldBuscarHabitacion.getText().trim();

        }catch (Exception ex){
            mostrarMensaje(ex.getMessage());
        }
        
    }

    public void listarHabitaciones(ActionEvent actionEvent) {
        cargarTabla();
    }
}
