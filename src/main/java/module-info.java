module cl.duoc.proyectojava {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens cl.duoc.proyectojava to javafx.fxml;
    exports cl.duoc.proyectojava;
}