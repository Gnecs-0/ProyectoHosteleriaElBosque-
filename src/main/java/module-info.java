module cl.duoc.hosteleria {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    opens cl.duoc.hosteleria to javafx.fxml;
    exports cl.duoc.hosteleria;
    exports cl.duoc.hosteleria.controller;
    opens cl.duoc.hosteleria.controller to javafx.fxml;
}