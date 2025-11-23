package com.example.ads;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

import ui.*;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
         new HorarioEstudianteView().start(stage);
        // new InscripcionEstudianteView().start(stage);
        // new LoginPageView().start(stage);
        // new AsignaturasView().start(stage);
        // new ClasesAsignaturaView().start(stage);
        // new BajaEstudiantesView().start(stage);
        // new ClasesDespuesDeBajaView().start(stage);
        // new ListadoSisoView().start(stage);
        // new ListadoView().start(stage);
        // new VistaDirectivoView().start(stage);
        // new ListadoEstudiantesFernandoCruzView().start(stage);
        // new GestionAsignaturasView().start(stage);
        // new NuevaClaseView().start(stage);
        // new ConsultaAcademicaView().start(stage);
        // new ConsultaAcademicaLuisDiasView().start(stage);
    }

    public static void main(String[] args) {
        launch();
    }
}