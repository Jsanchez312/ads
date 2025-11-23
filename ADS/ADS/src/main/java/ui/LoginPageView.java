package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class LoginPageView {

    public void start(Stage stage) {

        VBox root = new VBox();
        root.setStyle("-fx-background-color: white;");

        // ----------------------
        //   IMAGEN SUPERIOR
        // ----------------------
        //ImageView topImage = new ImageView(new Image("file:/mnt/data/2257cbb7-5f16-40e1-bb6f-3339a46fc414.png"));
        //topImage.setFitWidth(380);
        //topImage.setFitHeight(220);
        //topImage.setPreserveRatio(false);

        // ----------------------
        //    LOGO CIRCULAR
        // ----------------------
        Circle logo = new Circle(40);
        logo.setFill(Color.web("#0d3b4c"));

        Label logoText = new Label("U");
        logoText.setTextFill(Color.WHITE);
        logoText.setFont(Font.font(30));

        StackPane logoContainer = new StackPane(logo, logoText);
        logoContainer.setTranslateY(-40); // para que flote sobre la imagen


        // ----------------------
        //   CONTENIDO CENTRAL
        // ----------------------
        VBox content = new VBox(15);
        content.setPadding(new Insets(0, 25, 0, 25));
        content.setAlignment(Pos.CENTER);

        // Título
        Label title = new Label("¿Qué rol desempeña?");
        title.setFont(Font.font("Arial", 22));
        title.setStyle("-fx-font-weight: bold;");

        // Botones de rol
        Button rol1 = crearBotonRol("Director de carrera");
        Button rol2 = crearBotonRol("Directivo de departamento");
        Button rol3 = crearBotonRol("Estudiante");

        // Botón continuar
        Button continuar = new Button("Seleccione su rol y continue");
        continuar.setStyle("""
            -fx-background-color: #0d3b4c;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-font-weight: bold;
            -fx-background-radius: 20;
            -fx-padding: 10 20;
        """);
        continuar.setMaxWidth(Double.MAX_VALUE);

        content.getChildren().addAll(title, rol1, rol2, rol3, continuar);


        // ----------------------
        //     OLA DECORATIVA
        // ----------------------
        Pane ola = new Pane();
        ola.setMinHeight(120);
        ola.setStyle("-fx-background-color: #0d3b4c; -fx-shape: \"M0,100 C150,0 250,200 380,100 L380,220 L0,220 Z\";");


        // ----------------------
        //    ARMAR LA PANTALLA
        // ----------------------
        root.getChildren().addAll(logoContainer, content, ola);

        Scene scene = new Scene(root, 380, 720);
        stage.setTitle("Login Page");
        stage.setScene(scene);
        stage.show();
    }

    // --------------------------------------------------
    // BOTÓN DE OPCIÓN DE ROL
    // --------------------------------------------------
    private Button crearBotonRol(String texto) {
        Button btn = new Button(texto);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setStyle("""
            -fx-background-color: #e0e0e0;
            -fx-text-fill: black;
            -fx-font-size: 14px;
            -fx-background-radius: 20;
            -fx-padding: 10 20;
        """);

        btn.setMaxWidth(Double.MAX_VALUE);
        return btn;
    }
}
