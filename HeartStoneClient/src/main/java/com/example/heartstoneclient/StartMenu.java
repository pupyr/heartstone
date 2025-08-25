package com.example.heartstoneclient;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;
import server.Data;

import java.io.File;
import java.io.IOException;

public class StartMenu {

    @FXML
    public AnchorPane parent;

    @FXML
    public Pane screensaver;
    @FXML
    public Pane menu;
    @FXML
    public Pane startPane;
    @FXML
    public Pane optionPane;
    @FXML
    public Pane exitPane;

    @FXML
    public Pane loadPane;
    @FXML
    public Rectangle start;

    @FXML
    public Rectangle option;

    @FXML
    public Rectangle exit;

    @FXML
    public ImageView loading;

    static String path=HelloApplication.path+"src\\main\\resources\\музыка.mp3";

    static Media media=new Media(new File(path).toURI().toString());

    static MediaPlayer mediaPlayer=new MediaPlayer(media);

    @FXML
    public void initialize() {
        mediaPlayer.setVolume(0.1);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        mediaPlayer.play();
        FadeTransition ft=new FadeTransition();
        ft.setNode(screensaver);
        ft.setFromValue(1);
        ft.setToValue(0);
        ft.setDelay(Duration.seconds(3));
        ft.setDuration(Duration.seconds(1));
        ft.setOnFinished(actionEvent -> screensaver.setVisible(false));
        ft.play();
        parent.setOnMouseMoved(mouseEvent -> mediaPlayer.muteProperty().bind(parent.getScene().getWindow().focusedProperty().not()));
        HelloController.mouseWork(startPane);
        HelloController.mouseWork(optionPane);
        HelloController.mouseWork(exitPane);
        startPane.setOnMousePressed(mouseEvent -> {
            loadPane.setVisible(true);
            Timeline timeline1=new Timeline(new KeyFrame(Duration.millis(20),actionEvent ->
                    loading.setRotate(loading.getRotate()+3)));
            timeline1.setCycleCount(Animation.INDEFINITE);
            timeline1.play();
            new ServiceLoader().start();
        });
        exitPane.setOnMousePressed(mouseEvent -> ((Stage)parent.getScene().getWindow()).close());
    }

    private void game(){
        try {
            Stage stage= (Stage) parent.getScene().getWindow();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 1540, 860);
            stage.setScene(scene);
//            stage.setFullScreen(true);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private class ServiceLoader extends Service<Data>{

        ServiceLoader(){
            setOnSucceeded(e->{
                HelloController.dataFromReg= (Data) e.getSource().getValue();
                game();
            });
        }


        @Override
        protected Task<Data> createTask() {
            return new Task<>() {
                @Override
                protected Data call(){

                    udpClient udpClient = com.example.heartstoneclient.udpClient.getClient();
                    udpClient.registration(new Data("123"));
                    return udpClient.getServerData();
                }
            };
        }
    }
}
