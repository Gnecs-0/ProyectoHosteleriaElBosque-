package cl.duoc.hosteleria.controller;

import cl.duoc.hosteleria.model.Estandar;
import cl.duoc.hosteleria.model.Habitacion;
import cl.duoc.hosteleria.model.Huesped;
import cl.duoc.hosteleria.model.Suite;
import cl.duoc.hosteleria.repository.HabitacionRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.shape.Line;

import java.time.LocalDate;
import java.util.ArrayList;

public class HosteleriaController {
    private static final int max_habitaciones_por_huesped = 3;
    @FXML
    private Button ButtonBuscar;
    @FXML
    private Button ButtonListarTodo;
    @FXML
    private Label labelCantidadRegistrados;
    @FXML
    private Label labelSumaTotal;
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
    private TableColumn<Habitacion, String> tablecolumnPremium;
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

    public void initialize() {
        configurarColumnasTabla();
        cargarTabla();

        comboboxTipoClimatizacion.getItems().addAll("Ventilador", "Aire acondicionado", "Calefacción");
        comboboxTipoHabitacion.getItems().addAll("Estandar", "Suite");
        comboboxEstadoHabitacion.getItems().addAll("Disponible", "No disponible", "En limpieza");
        actualizarEstadoCamposTipo(null);
        comboboxTipoHabitacion.setOnAction(event -> {
            actualizarEstadoCamposTipo(comboboxTipoHabitacion.getValue());
        });

        tableviewHabitacion.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, seleccionada) -> {
            if (seleccionada != null) {
                cargarHabitacionEnFormulario(seleccionada);
            }
        });
    }

    private void actualizarEstadoCamposTipo(String tipoHabitacion) {
        labelCantidadCamas.setDisable(true);
        textfieldCantidadCamas.setDisable(true);
        labelTipoClimatizacion.setDisable(true);
        comboboxTipoClimatizacion.setDisable(true);
        labelMetrosCuadrados.setDisable(true);
        textfieldMetrosCuadrados.setDisable(true);
        labelEquipamientoPremium.setDisable(true);
        checkboxPemium.setDisable(true);

        if ("Estandar".equalsIgnoreCase(tipoHabitacion)) {
            labelCantidadCamas.setDisable(false);
            textfieldCantidadCamas.setDisable(false);
            labelTipoClimatizacion.setDisable(false);
            comboboxTipoClimatizacion.setDisable(false);
            textfieldMetrosCuadrados.clear();
            checkboxPemium.setSelected(false);
        } else if ("Suite".equalsIgnoreCase(tipoHabitacion)) {
            labelMetrosCuadrados.setDisable(false);
            textfieldMetrosCuadrados.setDisable(false);
            labelEquipamientoPremium.setDisable(false);
            checkboxPemium.setDisable(false);
            textfieldCantidadCamas.clear();
            comboboxTipoClimatizacion.setValue(null);
        }
    }

    private void configurarColumnasTabla() {

        tablecolumnRut.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getHuesped().getRut_huesped()));
        tablecolumnNombreHuesped.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getHuesped().getNombre_Huesped()));
        tablecolumnpApellido.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getHuesped().getP_apellido_huesped()));
        tablecolumnsApellido.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getHuesped().getS_apellido_huesped()));
        tablecolumnTelefono.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getHuesped().getTelefono()));


        tablecolumnCodigo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getCodigo_habitacion()));
        tablecolumnPiso.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getPiso()));
        tablecolumnCantidaPersonas.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getCantidad_personas()));
        tablecolumnFechaingreso.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getFecha_ingreso()));
        tablecolumnCantidadNoches.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getCant_noches()));
        tablecolumnEstadoHabitacion.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getEstado_habitacion()));


        tablecolumnPrecioHabitacion.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().calcularPrecioFinal()));

        tablecolumnTipoHabitacion.setCellValueFactory(cell ->
                new SimpleStringProperty((cell.getValue() instanceof Estandar) ? "Estándar" : "Suite"));

        tablecolumnCantidadCamas.setCellValueFactory(cell -> {
            if (cell.getValue() instanceof Estandar e) {
                return new SimpleObjectProperty<>(e.getCantidad_camas());
            }
            return new SimpleObjectProperty<>(null);
        });

        tablecolumnTipoClimatiacion.setCellValueFactory(cell -> {
            if (cell.getValue() instanceof Estandar e) {
                return new SimpleStringProperty(e.getTipo_Climatizacion());
            }
            return new SimpleStringProperty("-");
        });

        tablecolumnMetrosM2.setCellValueFactory(cell -> {
            if (cell.getValue() instanceof Suite s) {
                return new SimpleObjectProperty<>(s.getMetros_cuadrados());
            }
            return new SimpleObjectProperty<>(null);
        });

        tablecolumnPremium.setCellValueFactory(cell -> {
            if (cell.getValue() instanceof Suite s) {
                return new SimpleStringProperty(s.isEsPremium() ? "Premium" : "Básico");
            }
            return new SimpleStringProperty("-");
        });
    }

    private void cargarHabitacionEnFormulario(Habitacion h) {
        textfieldRutHuesped.setText(h.getHuesped().getRut_huesped());
        textfieldNombre.setText(h.getHuesped().getNombre_Huesped());
        textfieldpApellido.setText(h.getHuesped().getP_apellido_huesped());
        textfieldsApellido.setText(h.getHuesped().getS_apellido_huesped());
        textfieldTelefono.setText(String.valueOf(h.getHuesped().getTelefono()));

        textfieldCodigoHabitacion.setText(h.getCodigo_habitacion());
        textfieldCodigoHabitacion.setDisable(true);
        textfieldPiso.setText(String.valueOf(h.getPiso()));
        textfieldCantidadPersonas.setText(String.valueOf(h.getCantidad_personas()));
        textfieldPrecioHabitacion.setText(String.valueOf(h.getPrecio_habitacion()));
        datepickerFechaIngreso.setValue(h.getFecha_ingreso());
        textfieldCantidadNoches.setText(String.valueOf(h.getCant_noches()));
        comboboxEstadoHabitacion.setValue(h.getEstado_habitacion());

        if (h instanceof Estandar e) {
            comboboxTipoHabitacion.setValue("Estandar");
            actualizarEstadoCamposTipo("Estandar");
            textfieldCantidadCamas.setText(String.valueOf(e.getCantidad_camas()));
            comboboxTipoClimatizacion.setValue(e.getTipo_Climatizacion());
        } else if (h instanceof Suite s) {
            comboboxTipoHabitacion.setValue("Suite");
            actualizarEstadoCamposTipo("Suite");
            textfieldMetrosCuadrados.setText(String.valueOf(s.getMetros_cuadrados()));
            checkboxPemium.setSelected(s.isEsPremium());
        }
    }

    public void cargarTabla() {
        try {
            ArrayList<Habitacion> lista = new HabitacionRepository().obtenerHabitaciones();
            ObservableList<Habitacion> data = FXCollections.observableArrayList(lista);
            tableviewHabitacion.setItems(data);
            actualizarIndicadores(lista);
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    private void actualizarIndicadores(ArrayList<Habitacion> lista) {
        int cantidadTotal = lista.size();
        double sumaValorCalculado = 0;

        for (Habitacion h : lista) {
            sumaValorCalculado += h.calcularPrecioFinal();
        }

        if (labelCantidadRegistrados != null) {
            labelCantidadRegistrados.setText(String.valueOf(cantidadTotal));
        }
        if (labelSumaTotal != null) {
            labelSumaTotal.setText(String.format("$%,.0f", sumaValorCalculado));
        }
    }

    public void limpiarFormulario() {
        textfieldRutHuesped.clear();
        textfieldNombre.clear();
        textfieldpApellido.clear();
        textfieldsApellido.clear();
        textfieldTelefono.clear();
        textfieldCodigoHabitacion.clear();
        textfieldCodigoHabitacion.setDisable(false);
        textfieldPiso.clear();
        textfieldCantidadPersonas.clear();
        textfieldPrecioHabitacion.clear();
        datepickerFechaIngreso.setValue(null);
        textfieldCantidadNoches.clear();
        comboboxEstadoHabitacion.getSelectionModel().clearSelection();
        comboboxTipoHabitacion.getSelectionModel().clearSelection();
        textfieldCantidadCamas.clear();
        comboboxTipoClimatizacion.getSelectionModel().clearSelection();
        textfieldMetrosCuadrados.clear();
        checkboxPemium.setSelected(false);
        actualizarEstadoCamposTipo(null);
        labelMensaje.setText("");
        textfieldBuscarHabitacion.clear();
        tableviewHabitacion.getSelectionModel().clearSelection();
    }

    public void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    public void registrarHabitacion() {
        try {
            if (textfieldRutHuesped.getText().isBlank() || textfieldNombre.getText().isBlank() || textfieldpApellido.getText().isBlank() || textfieldsApellido.getText().isBlank() ||
                    textfieldTelefono.getText().isBlank() || textfieldCodigoHabitacion.getText().isBlank() || textfieldPiso.getText().isBlank() || textfieldCantidadPersonas.getText().isBlank() ||
                    textfieldPrecioHabitacion.getText().isBlank() || datepickerFechaIngreso.getValue() == null || textfieldCantidadNoches.getText().isBlank() || comboboxEstadoHabitacion.getValue() == null || comboboxTipoHabitacion.getValue() == null) {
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
            double precio_habitacion = Double.parseDouble(textfieldPrecioHabitacion.getText().trim());
            LocalDate fecha_ingreso = datepickerFechaIngreso.getValue();
            int cantidad_noches = Integer.parseInt(textfieldCantidadNoches.getText().trim());
            String estado_habitacion = comboboxEstadoHabitacion.getValue();
            String tipo_habitacion = comboboxTipoHabitacion.getValue();

            if (fecha_ingreso.isBefore(LocalDate.now())) {
                labelMensaje.setText("La fecha de ingreso no puede ser anterior a la fecha actual.");
                return;
            }

            Huesped huesped = new Huesped(rut_huesped, nombre_cliente, p_apellido_huesped, s_apellido_huesped, telefono);


            int habitacionesActuales = new HabitacionRepository().contarHabitacionesPorHuesped(huesped.getRut_huesped());
            if (habitacionesActuales >= max_habitaciones_por_huesped) {
                labelMensaje.setText("Registro rechazado: el huésped " + huesped.getRut_huesped() + " ya alcanzó el límite máximo de " + max_habitaciones_por_huesped + " habitaciones.");
                return;
            }

            if (new HabitacionRepository().obtenerHabitacion(codigo.toUpperCase()) != null) {
                labelMensaje.setText("Ya existe una habitación registrada con el código " + codigo.toUpperCase());
                return;
            }

            Habitacion habitacion;
            if (tipo_habitacion.equalsIgnoreCase("Estandar")) {
                if (textfieldCantidadCamas.getText().isBlank()) {
                    labelMensaje.setText("Ingrese cantidad de camas");
                    return;
                }
                if (comboboxTipoClimatizacion.getValue() == null) {
                    labelMensaje.setText("Seleccione un tipo de climatización");
                    return;
                }
                int cantidad_camas = Integer.parseInt(textfieldCantidadCamas.getText().trim());
                String tipo_climatizacion = comboboxTipoClimatizacion.getValue();
                habitacion = new Estandar(codigo, piso, cantidad_personas, precio_habitacion, fecha_ingreso, cantidad_noches, estado_habitacion, cantidad_camas, tipo_climatizacion, huesped);

            } else if (tipo_habitacion.equalsIgnoreCase("Suite")) {
                if (textfieldMetrosCuadrados.getText().isBlank()) {
                    labelMensaje.setText("Ingrese metros cuadrados");
                    return;
                }
                double metros_cuadrados = Double.parseDouble(textfieldMetrosCuadrados.getText().trim());
                boolean esPremium = checkboxPemium.isSelected();
                habitacion = new Suite(codigo, piso, cantidad_personas, precio_habitacion, fecha_ingreso, cantidad_noches, estado_habitacion, metros_cuadrados, esPremium, huesped);

            } else {
                labelMensaje.setText("Tipo de habitación inválida");
                return;
            }

            boolean resp = new HabitacionRepository().agregarHabitacion(habitacion);
            if (resp) {
                mostrarMensaje("Habitación registrada exitosamente");
                limpiarFormulario();
                cargarTabla();
            } else {
                mostrarMensaje("No se pudo registrar la habitación");
            }
        } catch (NumberFormatException e) {
            labelMensaje.setText("Debe ingresar valores numéricos válidos en los campos correspondientes");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    public void modificarHabitacion() {
        try {
            Habitacion seleccionada = tableviewHabitacion.getSelectionModel().getSelectedItem();
            if (seleccionada == null || textfieldCodigoHabitacion.getText().isBlank()) {
                labelMensaje.setText("Seleccione una habitación de la tabla para modificar");
                return;
            }

            if (textfieldRutHuesped.getText().isBlank() || textfieldNombre.getText().isBlank() || textfieldpApellido.getText().isBlank() || textfieldsApellido.getText().isBlank() ||
                    textfieldTelefono.getText().isBlank() || textfieldPiso.getText().isBlank() || textfieldCantidadPersonas.getText().isBlank() ||
                    textfieldPrecioHabitacion.getText().isBlank() || datepickerFechaIngreso.getValue() == null || textfieldCantidadNoches.getText().isBlank() || comboboxEstadoHabitacion.getValue() == null || comboboxTipoHabitacion.getValue() == null) {
                labelMensaje.setText("Complete todos los campos obligatorios");
                return;
            }

            String rut_cliente = textfieldRutHuesped.getText().trim();
            String nombre_cliente = textfieldNombre.getText().trim();
            String p_apellido_cliente = textfieldpApellido.getText().trim();
            String s_apellido_cliente = textfieldsApellido.getText().trim();
            int telefono = Integer.parseInt(textfieldTelefono.getText().trim());
            String codigo_habitacion = seleccionada.getCodigo_habitacion();
            int piso = Integer.parseInt(textfieldPiso.getText().trim());
            int cantidad_personas = Integer.parseInt(textfieldCantidadPersonas.getText().trim());
            double precio_habitacion = Double.parseDouble(textfieldPrecioHabitacion.getText().trim());
            LocalDate fecha_ingreso = datepickerFechaIngreso.getValue();
            int cantidad_noches = Integer.parseInt(textfieldCantidadNoches.getText().trim());
            String estado_habitacion = comboboxEstadoHabitacion.getValue();
            String tipo_habitacion = comboboxTipoHabitacion.getValue();

            Huesped huesped = new Huesped(rut_cliente, nombre_cliente, p_apellido_cliente, s_apellido_cliente, telefono);
            HabitacionRepository repo = new HabitacionRepository();

            if (!seleccionada.getHuesped().getRut_huesped().equalsIgnoreCase(huesped.getRut_huesped())) {
                int habitacionesNuevoHuesped = repo.contarHabitacionesPorHuesped(huesped.getRut_huesped());
                if (habitacionesNuevoHuesped >= max_habitaciones_por_huesped) {
                    labelMensaje.setText("Modificación rechazada: el huésped " + huesped.getRut_huesped() + " ya tiene el máximo de " + max_habitaciones_por_huesped + " habitaciones.");
                    return;
                }
            }

            Habitacion habitacion;
            if (tipo_habitacion.equalsIgnoreCase("Estandar")) {
                if (textfieldCantidadCamas.getText().isBlank()) {
                    labelMensaje.setText("Ingrese cantidad de camas");
                    return;
                }
                if (comboboxTipoClimatizacion.getValue() == null) {
                    labelMensaje.setText("Seleccione un tipo de climatización");
                    return;
                }
                int cantidad_camas = Integer.parseInt(textfieldCantidadCamas.getText().trim());
                String tipo_climatizacion = comboboxTipoClimatizacion.getValue();
                habitacion = new Estandar(codigo_habitacion, piso, cantidad_personas, precio_habitacion, fecha_ingreso, cantidad_noches, estado_habitacion, cantidad_camas, tipo_climatizacion, huesped);

            } else if (tipo_habitacion.equalsIgnoreCase("Suite")) {
                if (textfieldMetrosCuadrados.getText().isBlank()) {
                    labelMensaje.setText("Ingrese metros cuadrados");
                    return;
                }
                double metros_cuadrados = Double.parseDouble(textfieldMetrosCuadrados.getText().trim());
                boolean esPremium = checkboxPemium.isSelected();
                habitacion = new Suite(codigo_habitacion, piso, cantidad_personas, precio_habitacion, fecha_ingreso, cantidad_noches, estado_habitacion, metros_cuadrados, esPremium, huesped);

            } else {
                labelMensaje.setText("Tipo de habitación inválida");
                return;
            }

            boolean resp = repo.modificarHabitacion(habitacion);
            if (resp) {
                mostrarMensaje("Habitación actualizada exitosamente");
                limpiarFormulario();
                cargarTabla();
            } else {
                mostrarMensaje("No se pudo actualizar la habitación");
            }
        } catch (NumberFormatException e) {
            labelMensaje.setText("Debe ingresar valores numéricos válidos en los campos correspondientes");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    public void eliminarHabitacion() {
        try {
            Habitacion seleccionada = tableviewHabitacion.getSelectionModel().getSelectedItem();
            if (seleccionada == null) {
                labelMensaje.setText("Seleccione una habitación de la tabla para eliminar");
                return;
            }

            String codigo_habitacion = seleccionada.getCodigo_habitacion();
            boolean resp = new HabitacionRepository().eliminarHabitacion(codigo_habitacion);
            if (resp) {
                mostrarMensaje("Habitación eliminada exitosamente");
                limpiarFormulario();
                cargarTabla();
            } else {
                mostrarMensaje("No se pudo eliminar la habitación");
            }
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    public void buscarHabitacion(ActionEvent actionEvent) {
        try {
            if (textfieldBuscarHabitacion.getText().isBlank()) {
                labelMensaje.setText("Debe ingresar un código de habitación para buscar");
                return;
            }
            String codigo_habitacion = textfieldBuscarHabitacion.getText().trim().toUpperCase();
            Habitacion encontrada = new HabitacionRepository().obtenerHabitacion(codigo_habitacion);

            if (encontrada != null) {
                ArrayList<Habitacion> resultado = new ArrayList<>();
                resultado.add(encontrada);
                tableviewHabitacion.setItems(FXCollections.observableArrayList(resultado));
                labelMensaje.setText("");
            } else {
                labelMensaje.setText("No se encontró ninguna habitación con el código " + codigo_habitacion);
            }
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    public void listarTodo(ActionEvent actionEvent) {
        limpiarFormulario();
        cargarTabla();
    }
}
