module com.example.audionorte {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.audionorte to javafx.fxml;

    opens com.example.audionorte.controller to javafx.fxml;
    opens com.example.audionorte.model to javafx.base;

    exports com.example.audionorte;
}