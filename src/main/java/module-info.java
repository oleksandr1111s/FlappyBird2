module com.example.flappybird02 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.flappybird02 to javafx.fxml;
    exports com.example.flappybird02;
}