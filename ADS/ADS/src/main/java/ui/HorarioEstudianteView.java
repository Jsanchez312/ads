package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class HorarioEstudianteView {

    public void start(Stage stage) {

        // ROOT
        BorderPane root = new BorderPane();

        // --------------------------
        //  ENCABEZADO
        // --------------------------
        VBox header = new VBox(5);
        header.setStyle("-fx-background-color: #0d3b4c;");
        header.setPadding(new Insets(20));

        Label saludo = new Label("Buenos días,");
        saludo.setFont(Font.font(18));
        saludo.setTextFill(Color.WHITE);

        Label estudiante = new Label("Estudiante");
        estudiante.setFont(Font.font(14));
        estudiante.setTextFill(Color.WHITE);

        Button perfil = new Button("Estudiante");
        perfil.setStyle("""
            -fx-background-color: white;
            -fx-background-radius: 20px;
            -fx-text-fill: #0d3b4c;
            -fx-font-weight: bold;
            -fx-padding: 5 15;
        """);

        header.getChildren().addAll(saludo, estudiante, perfil);
        root.setTop(header);


        // --------------------------
        //  CONTENIDO CENTRAL
        // --------------------------
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));

        Label semestre = new Label("Horario 2025/2");
        semestre.setFont(Font.font(16));

        // --- TARJETA 1 ---
        VBox card1 = crearTarjeta(
                "BASES DE DATOS I – 3244",
                Color.web("#f5a623"),
                "Bianca Lopez - 504 - 3"
        );

        // --- TARJETA 2 ---
        VBox card2 = crearTarjeta(
                "PROGRAMACION AVANZADA – 3244",
                Color.web("#6cc24a"),
                "Gerardo Lopez - 204 - 51"
        );

        // --- AVISO ---
        VBox alert = new VBox();
        alert.setStyle("""
            -fx-background-color: white;
            -fx-padding: 15;
            -fx-background-radius: 10;
            -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 6, 0, 0, 2);
        """);
        alert.setAlignment(Pos.CENTER);

        Label avisoTxt = new Label("Le hacen falta por inscribir 13 créditos");
        alert.getChildren().add(avisoTxt);

        // --- BOTONES ---
        Button btnRetirar = botonPrincipal("Retirar asignatura");
        Button btnAñadir = botonPrincipal("Añadir asignatura");
        Button btnCambiar = botonPrincipal("Cambiar asignatura");

        content.getChildren().addAll(
                semestre, card1, card2, alert,
                btnRetirar, btnAñadir, btnCambiar
        );

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        root.setCenter(scroll);


        // --------------------------
        //  NAVBAR
        // --------------------------
        HBox navbar = new HBox(60);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: #0d3b4c;");
        navbar.setPadding(new Insets(15));

        Button navInicio = navButton("Inicio");
        Button navAsig = navButton("Asignaturas");
        Button navNotif = navButton("Notific.");

        navbar.getChildren().addAll(navInicio, navAsig, navNotif);

        root.setBottom(navbar);


        // --------------------------
        //  STAGE
        // --------------------------
        Scene scene = new Scene(root, 380, 720);
        stage.setScene(scene);
        stage.setTitle("Horario Estudiante");
        stage.show();
    }



    // -------------------------------------------------------------
    //  MÉTODOS AUXILIARES
    // -------------------------------------------------------------

    private VBox crearTarjeta(String titulo, Color puntoColor, String detalle) {
        VBox card = new VBox(8);
        card.setStyle("""
            -fx-background-color: white;
            -fx-padding: 15;
            -fx-background-radius: 12;
            -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0, 0, 2);
        """);

        Label title = new Label(titulo);
        title.setFont(Font.font(16));
        title.setStyle("-fx-font-weight: bold;");

        HBox info = new HBox(6);
        Circle punto = new Circle(5, puntoColor);
        Label detalleTxt = new Label(detalle);

        info.getChildren().addAll(punto, detalleTxt);

        card.getChildren().addAll(title, info);
        return card;
    }

    private Button botonPrincipal(String txt) {
        Button btn = new Button(txt);
        btn.setStyle("""
            -fx-background-color: #0d3b4c;
            -fx-text-fill: white;
            -fx-background-radius: 20;
            -fx-font-size: 14px;
            -fx-padding: 10 20;
        """);
        btn.setMaxWidth(Double.MAX_VALUE);
        return btn;
    }

    private Button navButton(String txt) {
        Button b = new Button(txt);
        b.setStyle("""
            -fx-background-color: transparent;
            -fx-text-fill: white;
            -fx-font-size: 14px;
        """);
        return b;
    }
}

