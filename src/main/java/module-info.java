module org.example.ejerciciopractico_desarrollointerfaces {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.ejerciciopractico_desarrollointerfaces to javafx.fxml;
    opens org.example.ejerciciopractico_desarrollointerfaces.controllers to javafx.fxml;
    exports org.example.ejerciciopractico_desarrollointerfaces;
}
