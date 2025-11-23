package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class NuevaClaseView {

    public void start(Stage stage) {
        VBox root = new VBox();
        root.setStyle("-fx-background-color: #F5F5F5;");
        root.setPrefWidth(390);
        root.setSpacing(15);

        //-----------------------------------------------------------------------
        // ENCABEZADO SUPERIOR
        //-----------------------------------------------------------------------
        VBox header = new VBox();
        header.setPrefHeight(150);
        header.setStyle("-fx-background-color: #0E4C64;");
        header.setPadding(new Insets(20));

        Label saludo = new Label("Adición clase");
        saludo.setTextFill(Color.WHITE);
        saludo.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        HBox perfil = new HBox();
        perfil.setAlignment(Pos.CENTER_RIGHT);
        perfil.setSpacing(10);
        Label rol = new Label("D.Carrera");
        rol.setTextFill(Color.WHITE);

        Circle avatar = new Circle(15);
        avatar.setFill(Color.WHITE);

        perfil.getChildren().addAll(rol, avatar);
        header.getChildren().addAll(saludo, perfil);

        //-----------------------------------------------------------------------
        // TÍTULO DE SECCIÓN
        //-----------------------------------------------------------------------
        VBox titulo = new VBox(5);
        titulo.setPadding(new Insets(10, 20, 0, 20));

        Label principal = new Label("Agregar una nueva clase");
        principal.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        titulo.getChildren().add(principal);

        //-----------------------------------------------------------------------
        // FORMULARIO
        //-----------------------------------------------------------------------
        VBox form = new VBox();
        form.setSpacing(12);
        form.setPadding(new Insets(10, 20, 10, 20));

        form.getChildren().addAll(
                inputText("Profesor que la va a dictar", "profesor..."),
                inputText("¿En qué horario la va a dictar?", "horario..."),
                inputText("¿En qué salón se hará la clase?", "salón..."),
                inputText("Cupo máximo de estudiantes", "cupo max..."),
                selectableField("¿En qué semestre se cursa esta clase?", "escoja el semestre")
        );

        //-----------------------------------------------------------------------
        // BOTÓN REGISTRAR
        //-----------------------------------------------------------------------
        Button registrar = new Button("Registrar clase");
        registrar.setPrefWidth(330);
        registrar.setPrefHeight(40);
        registrar.setStyle(
                "-fx-background-color: #0E4C64; -fx-text-fill: white; -fx-font-weight: bold;" +
                        "-fx-background-radius: 20;"
        );

        VBox registrarContenedor = new VBox(registrar);
        registrarContenedor.setPadding(new Insets(10));
        registrarContenedor.setAlignment(Pos.CENTER);

        //-----------------------------------------------------------------------
        // FOOTER (NAVBAR)
        //-----------------------------------------------------------------------
        HBox footer = new HBox();
        footer.setPrefHeight(65);
        footer.setSpacing(70);
        footer.setAlignment(Pos.CENTER);
        footer.setStyle("-fx-background-color: #0E4C64;");

        footer.getChildren().addAll(
                menuItem("Inicio"),
                menuItem("Asignaturas"),
                menuItem("Notific.")
        );

        //-----------------------------------------------------------------------
        // ARMAR TODO
        //-----------------------------------------------------------------------
        root.getChildren().addAll(
                header,
                titulo,
                form,
                registrarContenedor,
                footer
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 390, 844);
        stage.setScene(scene);
        stage.setTitle("Nueva clase");
        stage.show();
    }

    //----------------------------------------------------------------------------------
    // COMPONENTES REUTILIZABLES
    //----------------------------------------------------------------------------------

    private VBox inputText(String label, String placeholder) {
        Label l = new Label(label);
        TextField tf = new TextField();
        tf.setPromptText(placeholder);
        tf.setPrefHeight(35);
        tf.setStyle("-fx-background-radius: 10; -fx-padding: 5 10 5 10;");
        VBox box = new VBox(l, tf);
        box.setSpacing(5);
        return box;
    }

    private VBox selectableField(String label, String placeholder) {
        Label l = new Label(label);

        HBox boxField = new HBox();
        boxField.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        boxField.setPadding(new Insets(8));
        boxField.setAlignment(Pos.CENTER_LEFT);
        boxField.setSpacing(10);

        Label p = new Label(placeholder);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label flecha = new Label(">");
        flecha.setStyle("-fx-text-fill: gray; -fx-font-size: 16;");

        boxField.getChildren().addAll(p, spacer, flecha);

        VBox box = new VBox(l, boxField);
        box.setSpacing(5);
        return box;
    }

    private VBox menuItem(String text) {
        Label l = new Label(text);
        l.setTextFill(Color.WHITE);
        l.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        VBox box = new VBox(l);
        box.setAlignment(Pos.CENTER);
        return box;
    }
}