package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class GestionAsignaturasView {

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

        Label saludo = new Label("Buenos días,\nDirector de carrera!");
        saludo.setTextFill(Color.WHITE);
        saludo.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        // Perfil pequeño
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
        // BOTÓN PRINCIPAL - CREAR Y GESTIONAR ASIGNATURAS
        //-----------------------------------------------------------------------
        Button gestionarBtn = new Button("Crear y gestionar asignaturas");
        gestionarBtn.setPrefWidth(330);
        gestionarBtn.setPrefHeight(40);
        gestionarBtn.setStyle(
                "-fx-background-color: #0E4C64; -fx-text-fill: white; -fx-font-weight: bold;" +
                        "-fx-background-radius: 20;"
        );
        gestionarBtn.setAlignment(Pos.CENTER);

        //-----------------------------------------------------------------------
        // BUSCADOR
        //-----------------------------------------------------------------------
        TextField buscador = new TextField();
        buscador.setPromptText("busque por código, nombre o semestre");
        buscador.setPrefWidth(320);
        buscador.setStyle("-fx-background-radius: 15; -fx-padding: 5 10 5 10;");

        //-----------------------------------------------------------------------
        // SECCIÓN “Nueva asignatura”
        //-----------------------------------------------------------------------
        HBox nuevaAsignaturaTitulo = new HBox();
        nuevaAsignaturaTitulo.setSpacing(10);
        nuevaAsignaturaTitulo.setAlignment(Pos.CENTER_LEFT);
        nuevaAsignaturaTitulo.setPadding(new Insets(10, 20, 0, 20));

        Circle punto = new Circle(6, Color.web("#0E4C64"));
        Label nuevaAsigLabel = new Label("Nueva asignatura");
        nuevaAsigLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        nuevaAsignaturaTitulo.getChildren().addAll(punto, nuevaAsigLabel);

        //-----------------------------------------------------------------------
        // FORMULARIO
        //-----------------------------------------------------------------------
        VBox form = new VBox();
        form.setSpacing(12);
        form.setPadding(new Insets(10, 20, 10, 20));

        form.getChildren().addAll(
                inputText("Digite el código de la asignatura", "código..."),
                inputText("Nombre de la asignatura", "nombre..."),
                inputText("¿Cuántos créditos tiene?", "créditos..."),
                selectableField("¿Qué pre-requisitos tiene?", "pre-requisitos"),
                selectableField("¿Qué co-requisitos tiene?", "co-requisitos"),
                toggleField("¿Necesita Inglés?"),
                selectableField("¿Qué clase quiere añadirle?", "escoja la clase")
        );

        //-----------------------------------------------------------------------
        // BOTÓN REGISTRAR
        //-----------------------------------------------------------------------
        Button registrar = new Button("Registrar asignatura");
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
                gestionarBtn,
                buscador,
                nuevaAsignaturaTitulo,
                form,
                registrarContenedor,
                footer
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 390, 844);
        stage.setScene(scene);
        stage.setTitle("Gestión de asignaturas");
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

    private VBox toggleField(String label) {
        Label l = new Label(label);
        ToggleButton toggle = new ToggleButton();
        toggle.setPrefWidth(50);
        toggle.setPrefHeight(25);
        toggle.setStyle("-fx-background-radius: 15; -fx-background-color: lightgray;");

        VBox box = new VBox(l, toggle);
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
