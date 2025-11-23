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

public class ConsultaAcademicaView {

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

        Label saludo = new Label("Consulta académica");
        saludo.setTextFill(Color.WHITE);
        saludo.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        HBox perfil = new HBox();
        perfil.setAlignment(Pos.CENTER_RIGHT);
        perfil.setSpacing(10);
        Label rol = new Label("Directivo");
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

        Label principal = new Label("¿Qué clase quiere inspeccionar?");
        principal.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        titulo.getChildren().add(principal);

        //-----------------------------------------------------------------------
        // LISTA DE CLASES
        //-----------------------------------------------------------------------
        VBox listaClases = new VBox(15);
        listaClases.setPadding(new Insets(10, 20, 10, 20));

        listaClases.getChildren().addAll(
                claseItem("3244 - BASES DE DATOS I", "Blanca López", "Jueves 5–7pm", "504–3"),
                claseItem("6784 - SISTEMAS OPERATIVOS", "Fernando Cruz", "Jueves 7–9pm", "508–3"),
                claseItem("5686 - PROGRAMACIÓN AVANZADA", "Gerardo Lopez", "Lunes 4–7pm", "204–51")
        );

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
                listaClases,
                footer
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 390, 844);
        stage.setScene(scene);
        stage.setTitle("Consulta académica");
        stage.show();
    }

    //----------------------------------------------------------------------------------
    // COMPONENTES REUTILIZABLES
    //----------------------------------------------------------------------------------

    private VBox claseItem(String codigoNombre, String profesor, String horario, String salon) {
        Label nombreLabel = new Label(codigoNombre);
        nombreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        Label profesorLabel = new Label(profesor);
        Label horarioLabel = new Label(horario);
        Label salonLabel = new Label(salon);

        VBox datos = new VBox(3, profesorLabel, horarioLabel, salonLabel);
        datos.setPadding(new Insets(5, 0, 0, 0));

        Button boton = new Button("+");
        boton.setPrefSize(30, 30);
        boton.setStyle("-fx-background-color: #0E4C64; -fx-text-fill: white; -fx-font-weight: bold;");

        HBox fila = new HBox(10, new VBox(nombreLabel, datos), boton);
        fila.setAlignment(Pos.CENTER_LEFT);
        fila.setPadding(new Insets(10));
        fila.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #CCCCCC;");
        return new VBox(fila);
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
