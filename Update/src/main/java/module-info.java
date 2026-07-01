module org.example.update {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.update to javafx.fxml;
    exports org.example.update;
}