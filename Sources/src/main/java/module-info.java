module com.example.sources {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sources to javafx.fxml;
    exports com.example.sources;
}