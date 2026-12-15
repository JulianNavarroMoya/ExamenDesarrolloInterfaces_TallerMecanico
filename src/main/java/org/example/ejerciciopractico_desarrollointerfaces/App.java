package org.example.ejerciciopractico_desarrollointerfaces;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Arranque de la aplicación del taller AutoPlus.
 * Carga la ventana principal y la muestra.
 */
public class App extends Application {

    /**
     * Crea la escena principal a partir de principal.fxml.
     *
     * @param stage ventana principal de la aplicación
     * @throws Exception si el FXML no se puede cargar
     */
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("principal.fxml"));
        Scene scene = new Scene(loader.load(), 900, 600);
        scene.getStylesheets().add(App.class.getResource("estilos.css").toExternalForm());

        stage.setTitle("Taller AutoPlus");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Punto de entrada del programa.
     *
     * @param args argumentos de línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        launch(args);
    }
}
