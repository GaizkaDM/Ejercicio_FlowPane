package com.gaizkaFrost;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.scene.text.Text;

/**
 * Controlador de la vista FXML asociada a los FlowPane.
 * <p>
 * Se encarga de inicializar y configurar los tres paneles de tipo {@link FlowPane}
 * definidos en el archivo FXML. Cada panel recibe una alineación diferente
 * y se le añaden elementos (un texto descriptivo y tres botones).
 * </p>
 */
public class FlowPaneController {

    /**
     * Primer FlowPane definido en el FXML (id: flp1).
     * Configurado con alineación {@link Pos#BOTTOM_RIGHT}.
     */
    @FXML
    private FlowPane flp1;

    /**
     * Segundo FlowPane definido en el FXML (id: flp2).
     * Configurado con alineación {@link Pos#BOTTOM_LEFT}.
     */
    @FXML
    private FlowPane flp2;

    /**
     * Tercer FlowPane definido en el FXML (id: flp3).
     * Configurado con alineación {@link Pos#CENTER}.
     */
    @FXML
    private FlowPane flp3;

    /**
     * Método de inicialización automática.
     * <p>
     * Es invocado por JavaFX una vez cargado el archivo FXML.
     * Aquí se llama a {@link #configFlowPane(FlowPane, Pos)} para configurar
     * cada uno de los tres FlowPane con su respectiva alineación y componentes.
     * </p>
     */
    @FXML
    private void initialize() {
        configFlowPane(flp1, Pos.BOTTOM_RIGHT);
        configFlowPane(flp2, Pos.BOTTOM_LEFT);
        configFlowPane(flp3, Pos.CENTER);
    }

    /**
     * Configura un {@link FlowPane} con una alineación específica y le añade elementos.
     * <ul>
     *     <li>Un {@link Text} que indica la alineación aplicada.</li>
     *     <li>Tres botones con etiquetas "Button 1", "Button 2" y "Button 3".</li>
     * </ul>
     *
     * @param fp        el FlowPane a configurar
     * @param alignment la alineación que se aplicará al FlowPane
     */
    private void configFlowPane(FlowPane fp, Pos alignment) {
        fp.setAlignment(alignment);
        fp.getChildren().addAll(
                new Text(alignment.toString()),
                new Button("Button 1"),
                new Button("Button 2"),
                new Button("Button 3")
        );
    }
}
