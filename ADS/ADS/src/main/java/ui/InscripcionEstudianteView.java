package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class InscripcionEstudianteView {

    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        // --------------------------
        //  HEADER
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


        // -------------------------
        // CONTENIDO PRINCIPAL
        // -------------------------
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));

        // Título tipo card
        Button tituloCard = new Button("Asignaturas disponibles");
        tituloCard.setStyle("""
            -fx-background-color: #0d3b4c;
            -fx-text-fill: white;
            -fx-font-size: 16px;
            -fx-font-weight: bold;
            -fx-background-radius: 30;
            -fx-padding: 10 20;
        """);
        tituloCard.setDisable(true);
        tituloCard.setOpacity(1);

        content.getChildren().add(tituloCard);


        // -------------------------
        // LISTA DE ASIGNATURAS
        // -------------------------

        content.getChildren().add(
                asignaturaItem(
                        "/mnt/data/e959b2af-ba2f-42be-80ef-8249f37465c6.png",
                        "3244- BASES DE DATOS I\nBianca López\nJueves 5–7pm\n504-3\n23 cupos disponible"
                )
        );

        content.getChildren().add(
                asignaturaItem(
                        "/mnt/data/e959b2af-ba2f-42be-80ef-8249f37465c6.png",
                        "6784- SISTEMAS OPERATIVOS\nFernando Cruz\nJueves 7–9am\n508-3\n1 cupo disponible"
                )
        );

        content.getChildren().add(
                asignaturaItem(
                        "/mnt/data/e959b2af-ba2f-42be-80ef-8249f37465c6.png",
                        "5686- PROGRAMACIÓN AVANZADA\nGerardo Lopez\nLunes 4–7pm\n204-51\n6 cupos disponible"
                )
        );


        // -----------------------------------
        // BOTÓN INGRESAR A MI HORARIO
        // -----------------------------------
        Button btnIngresar = new Button("Ingresar a mi horario");
        btnIngresar.setStyle("""
            -fx-background-color: #0d3b4c;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-padding: 10 20;
            -fx-background-radius: 20;
        """);
        btnIngresar.setMaxWidth(Double.MAX_VALUE);

        content.getChildren().add(btnIngresar);


        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        root.setCenter(scroll);


        // -------------------------
        // NAVBAR
        // -------------------------
        HBox navbar = new HBox(60);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: #0d3b4c;");
        navbar.setPadding(new Insets(15));

        Button navInicio = navButton("Inicio");
        Button navAsig = navButton("Asignaturas");
        Button navNotif = navButton("Notific.");

        navbar.getChildren().addAll(navInicio, navAsig, navNotif);

        root.setBottom(navbar);


        // -------------------------
        // SCENE
        // -------------------------
        Scene scene = new Scene(root, 380, 720);
        stage.setScene(scene);
        stage.setTitle("Inscripción Estudiante");
        stage.show();
    }


    // ======================================================================
    // MÉTODOS AUXILIARES
    // ======================================================================

    private HBox asignaturaItem(String imagePath, String info) {

        HBox box = new HBox(15);
        box.setPadding(new Insets(10));
        box.setAlignment(Pos.CENTER_LEFT);

        ImageView img = new ImageView(new Image("file:" + imagePath));
        img.setFitHeight(90);
        img.setFitWidth(90);
        img.setPreserveRatio(true);

        Label infoTxt = new Label(info);
        infoTxt.setFont(Font.font(14));

        Button btnMas = new Button("+");
        btnMas.setStyle("""
            -fx-background-color: #0d3b4c;
            -fx-text-fill: white;
            -fx-font-size: 18px;
            -fx-font-weight: bold;
            -fx-background-radius: 50%;
            -fx-pref-width: 35;
            -fx-pref-height: 35;
        """);

        box.getChildren().addAll(img, infoTxt, btnMas);
        return box;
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
