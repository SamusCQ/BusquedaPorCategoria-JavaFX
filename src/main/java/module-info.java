module com.example.busquedaporcategoria {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.busquedaporcategoria to javafx.fxml;
    exports com.example.busquedaporcategoria;
}