package com.gaizkaFrost;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Clase principal de la aplicación JavaFX.
 * <p>
 * Esta clase extiende {@link Application} y sirve como punto de entrada para
 * la aplicación gráfica. Se encarga de cargar el archivo FXML, aplicar la hoja de estilos
 * CSS y mostrar la ventana principal (Stage).
 * </p>
 */
public class App extends Application {

    /**
     * Método de inicio de la aplicación JavaFX.
     * <p>
     * Se ejecuta automáticamente al lanzar la aplicación con {@link #main(String[])}
     * y es el encargado de configurar la ventana principal.
     * </p>
     *
     * @param stage la ventana principal (Stage) proporcionada por el sistema JavaFX
     * @throws Exception si ocurre algún error al cargar el archivo FXML o los recursos
     */
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("fp.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 670, 120);
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
        stage.setTitle("FlowPane Alignment");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Método principal de la aplicación.
     * <p>
     * Llama al método {@link Application#launch(String...)} para iniciar
     * la aplicación JavaFX.
     * </p>
     *
     * @param args argumentos de línea de comandos (no se utilizan en este caso)
     */
    public static void main(String[] args) {
        launch();
    }
}

