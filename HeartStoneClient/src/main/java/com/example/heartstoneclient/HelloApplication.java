package com.example.heartstoneclient;

import javafx.application.Application;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.File;
import java.io.IOException;
import java.util.Objects;

public class HelloApplication extends Application {

    static File currentDirFile = new File(".");
    public static String cur_dir = currentDirFile.getAbsolutePath();

    public static String path = "";// "C:\\Users\\Олег\\Desktop\\HeartStoneClient\\";

    static String name;
    static boolean opening;
    @Override
    public void start(Stage stage) throws IOException {
        stage.initStyle(StageStyle.DECORATED);
        stage.setFullScreenExitHint("");
        Image image =new Image(path+"src\\main\\resources\\pngwing.com (26).png");
        stage.getIcons().add(image);
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("startMenu.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1550, 800, Color.BLACK);
//        stage.setFullScreen(true);
        stage.setTitle("Есока");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String... args) {
        String[] mass = cur_dir.split("\\\\");
        for(String str: mass)
            if(!Objects.equals(str, ".")) path=path+str+"\\\\";
            else path = path+"..\\HeartstoneClient\\";
        name="пудж";
        opening=false;
        launch();
    }

    public static void main2() {
        String[] mass = cur_dir.split("\\\\");
        for(String str: mass)
            if(!Objects.equals(str, ".")) path=path+str+"\\\\";
            else path = path+"..\\HeartstoneClient\\";
        name = "течес";
        opening = true;
        launch();
    }
}