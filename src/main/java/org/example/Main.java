package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        //Creamos el texto el boton y la etiqueta
        TextField campoTexto = new TextField();
        Button boton = new Button("Mover texto y limpiar");
        Label etiqueta = new Label();

        //Ponemos para que en el boton se limpie el texto cuando se cliquea
        boton.setOnAction(event -> {
            etiqueta.setText(campoTexto.getText());
            campoTexto.clear();
        });

        VBox layout = new VBox(10, campoTexto, boton, etiqueta);
        Scene scene = new Scene(layout, 300, 200);

        primaryStage.setTitle("Ejercicio 9");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}