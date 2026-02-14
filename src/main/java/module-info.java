module edu.farmingdale.module03homework {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens edu.farmingdale.module03homework to javafx.fxml;
    exports edu.farmingdale.module03homework;
}