module com.gaizkaFrost {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.gaizkaFrost to javafx.fxml;
    exports com.gaizkaFrost;
}