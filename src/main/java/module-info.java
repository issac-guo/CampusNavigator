module org.example.campusnavigator {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.campusnavigator to javafx.fxml;
    exports org.example.campusnavigator;
}