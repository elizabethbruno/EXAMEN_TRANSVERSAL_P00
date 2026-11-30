module com.example.audionorte {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.audionorte to javafx.fxml;
    exports com.example.audionorte;
}