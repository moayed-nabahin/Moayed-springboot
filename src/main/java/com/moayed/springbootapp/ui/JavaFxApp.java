package com.moayed.springbootapp.ui;

import com.moayed.springbootapp.SpringbootappApplication;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

public class JavaFxApp extends Application {

    private ConfigurableApplicationContext ctx;

    @Override
    public void init() {
        ctx = new SpringApplicationBuilder(SpringbootappApplication.class).run();
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/StudentView.fxml"));
        loader.setControllerFactory(ctx::getBean);
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Student Manager");
        stage.show();
    }

    @Override
    public void stop() {
        ctx.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
