module com.usv.lab06ave {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens com.usv.lab06ave to javafx.fxml;
    exports com.usv.lab06ave;
}