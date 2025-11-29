module org.example.campusnavigator {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;


    opens org.example.campusnavigator to javafx.fxml;
    exports org.example.campusnavigator;
}