package com.example.heartstoneclient;

import cardsPack.Animal.cP1.Animal11;
import cardsPack.Animal.cP1.Animal112;
import cardsPack.Animal.cP1.Animal14;
import cardsPack.Animal.cP1.Animal22;
import cardsPack.Animal.cP2.Animal32;
import cardsPack.Bot.cP1.Bot12;
import cardsPack.Bot.cP1.Bot21;
import cardsPack.Card;
import cardsPack.Demon.cP1.Demon11;
import cardsPack.Demon.cP1.Demon112;
import cardsPack.Demon.cP1.Demon22;
import cardsPack.Dragon.cP1.Dragon12;
import cardsPack.GameCard;
import javafx.animation.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.effect.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.*;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import javafx.scene.text.Text;
import javafx.util.Duration;
import server.Data;
import server.Main;

import java.util.*;

public class HelloController {

    public static Data dataFromReg;

    ServiceFighter service=new ServiceFighter();

    String src=HelloApplication.path+"src\\main\\resources\\";
    int round=0;

    int roundAdder=4;
    SimpleStringProperty level=new SimpleStringProperty("1");
    private static udpClient client;
    static double CardStandardSizeW;
    static double CardStandardSizeH;
    ArrayList<GameCard> team=new ArrayList<>();

    private final LinkedHashMap<String, String> mapImage=new LinkedHashMap<>(){{
        put("Гиена", "cP1\\Animal22.jpg");
        put("Кот","cP1\\Animal11.jpg");
        put("Обезьяна","cP1\\Animal14.jpg");
        put("Котенок","cP1\\Animal112.jpg");
        put("Мерзкий бес","cP1\\Demon11.jpg");
        put("Бес","cP1\\Demon112.jpg");
        put("Пройдоха","cP1\\Demon22.jpg");
        put("Красный дракончик","cP1\\Dragon12.jpg");
        put("Микромумия","cP1\\Bot12.jpg");
        put("Собака","cP1\\Bot21.jpg");
        put("Бешеный завролиск","cP2\\Animal32.jpg");
    }};

    private final LinkedHashMap<String, Card> mapCards=new LinkedHashMap<>(){{
        put("cP1\\Animal22.jpg", new Animal22());
        put("cP1\\Animal11.jpg",new Animal11());
        put("cP1\\Animal14.jpg",new Animal14());
        put("cP1\\Animal112.jpg",new Animal112());
        put("cP1\\Demon11.jpg",new Demon11());
        put("cP1\\Demon112.jpg",new Demon112());
        put("cP1\\Demon22.jpg",new Demon22());
        put("cP1\\Dragon12.jpg",new Dragon12());
        put("cP1\\Bot12.jpg",new Bot12());
        put("cP1\\Bot21.jpg",new Bot21());
        put("cP2\\Animal32.jpg",new Animal32());
    }};

    @FXML
    public ImageView exitButton;
    @FXML
    public ImageView enemyPanelImage;
    @FXML
    public ImageView ourPanelImage;
    @FXML
    public AnchorPane parent;
    @FXML
    public Pane mainPane;
    @FXML
    public Text message;
    @FXML
    public Text time;
    @FXML
    public Text gold;
    @FXML
    public Text lives;

    @FXML
    public HBox CardsPanel;

    @FXML
    public HBox enemyPanel;

    @FXML
    public ImageView nextCards;

    @FXML
    public HBox ourPanel;

    @FXML
    public ImageView updateTawerna;

    @FXML
    public Group startFight;

    @FXML
    public Circle refresh;

    @FXML
    public Pane refreshPane;

    @FXML
    public Circle levelUp;

    @FXML
    public Pane levelUpPane;

    @FXML
    public Circle freeze;

    @FXML
    public Pane freezePane;

    @FXML
    public Text tawernaLevel;

    @FXML
    public Text tawernaCost;

    LinkedHashMap<Integer,Node> mapNode=new LinkedHashMap<>();
    @FXML
    public void initialize() {
        String[] mass = Main.cur_dir.split("\\\\");
        for(String str: mass)
            if(!Objects.equals(str, ".")) Main.path=Main.path+str+"\\\\";
            else Main.path = Main.path+"..\\HeartstoneClient\\";
        tawernaLevel.textProperty().bind(level);
        parent.layout();
        mainPane.layout();
        gold.setText("3");
        lives.setText("40");
        ourPanel.setSpacing(10);
        ourPanel.setAlignment(Pos.BASELINE_CENTER);
        enemyPanel.setSpacing(10);
        enemyPanel.setAlignment(Pos.BASELINE_CENTER);
        CardsPanel.setSpacing(-70);
        mapNode.put(0,ourPanel);
        mapNode.put(1,enemyPanel);
        client=udpClient.getClient();
        mouseWork(freezePane);
        mouseWork(refreshPane);
        mouseWork(levelUpPane);
        freeze.setOnMouseClicked(mouseEvent -> {
            if(client.freeze()) {
                ColorAdjust colorAdjust=new ColorAdjust(1,0.15,0,0.09);
                enemyPanelImage.setEffect(colorAdjust);
            }
            else {
                ColorAdjust colorAdjust=new ColorAdjust(0,0.15,0,0.09);
                enemyPanelImage.setEffect(colorAdjust);
            }
        });
        levelUp.setOnMouseClicked(mouseEvent -> {
            if(client.levelUp()){
                gold.setText(String.valueOf(Integer.parseInt(gold.getText())-Integer.parseInt(tawernaCost.getText())));
                roundAdder=4;
                level.setValue(String.valueOf(Integer.parseInt(level.getValue())+1));
                tawernaCost.setText(String.valueOf(roundAdder+Integer.parseInt(level.getValue())));
            }else animation(levelUp,levelUp);
        });
        refresh.setOnMouseClicked(mouseEvent -> {
            Data data=client.refreshCards();
            if(data.isAnswer()){
                gold.setText(String.valueOf(((Integer.parseInt(gold.getText()))-1)));
                setBuyCards(data);
            }else animation(refresh,refresh);
        });
        Data data= dataFromReg;
        startFight.setVisible(false);
        setField(data);
        service.start();
    }

    private void setField(Data data){
        tawernaCost.setText(String.valueOf(roundAdder+Integer.parseInt(level.getValue())));
        if(Integer.parseInt(tawernaCost.getText())>0)roundAdder--;
        if(Integer.parseInt(gold.getText())<10)gold.setText(String.valueOf(3+round++));
        ourPanel.getChildren().clear();

        for (GameCard g: team) {
            Image image=new Image(HelloApplication.path+"src\\main\\resources\\"+ mapImage.get(g.getName()));
            ImageView imageView=new ImageView(image);
            imageView.setEffect(new DropShadow());
            Group group=Card.cardGroup(imageView,g.getLevel(),g.getAttack(),g.getHealth());
            soldCard(group);
            ourPanel.getChildren().add(group);
        }
        setBuyCards(data);

        for (Node image:CardsPanel.getChildren()) {
            addToTeam(image);
        }

        for (Node image:ourPanel.getChildren()) {
            soldCard(image);
        }
    }

    private void addToTeam(Node image){
        image.setOnMouseReleased(mouseEvent -> {
            if(moveCard(109,1391,400,550,mouseEvent)) {
                int i = ourPanel.getChildren().size();
                ourPanel.layout();
                mainPane.layout();
                for(int j=0;j<ourPanel.getChildren().size();j++){
                    if(mouseEvent.getSceneX()-200<ourPanel.getChildren().get(j).getLayoutX()) {
                        i = j;
                        break;
                    }
                }
                if (client.setCard(CardsPanel.getChildren().indexOf(image),i)) {
                    soldCard(image);
                    image.setScaleX(1);
                    image.setScaleY(1);
                    CardsPanel.getChildren().remove(image);
                    ourPanel.getChildren().add(i,image);
                    String[] s=((ImageView) ((Group) image).getChildren().get(0)).getImage().getUrl().split("\\\\");
                    Group[] g=mapCards.get(s[s.length-2]+"\\"+s[s.length-1]).specialVisualSkill(ourPanel,i);
                    if(g!=null)for (Group gr:g) {
                        soldCard(gr);
                    }
                } else animation(image,new Rectangle(CardStandardSizeW, CardStandardSizeH));
            }
            image.setTranslateX(0);
            image.setTranslateY(0);
        });
    }

    private void soldCard(Node image){
        image.setOnMouseReleased(mouseEvent -> {
            if(moveCard(0,1500,0,216,mouseEvent)) {
                if (client.soldCard(ourPanel.getChildren().indexOf(image))) {
                    gold.setText(String.valueOf(Integer.parseInt(gold.getText())+1));
                    ourPanel.getChildren().remove(image);
                }
            }
            image.setTranslateX(0);
            image.setTranslateY(0);
        });
    }
    public static void mouseWork(Pane group){
        group.setOnMouseEntered(mouseEvent -> {
            ColorAdjust colorAdjust=new ColorAdjust(0,0,0.1,0);
            group.setEffect(colorAdjust);
        });
        group.setOnMouseExited(mouseEvent -> group.setEffect(null));
        group.setOnMousePressed(mouseEvent -> {
            ColorAdjust colorAdjust=new ColorAdjust(0,0,-0.3,0);
            group.setEffect(colorAdjust);
        });
        group.setOnMouseReleased(mouseEvent -> group.setEffect(null));
    }
    private void animation(Node node, Shape shape) {
        StrokeTransition st = new StrokeTransition();
        try {
            ((Group) node).getChildren().add(shape);
        }catch (ClassCastException ignored){}
        st.setShape(shape);
        st.setAutoReverse(true);
        st.setCycleCount(2);
        st.setDuration(Duration.seconds(0.2));
        shape.setFill(Color.color(0, 0, 0, 0));
        st.setFromValue(Color.color(0, 0, 0, 0));
        shape.setStrokeWidth(10);
        st.setToValue(Color.color(0.8, 0, 0, 1));
        st.play();
    }

    private void setBuyCards(Data data){
        enemyPanel.getChildren().clear();
        for (Card card:data.getCards()) {
            Image image=new Image(HelloApplication.path+"src\\main\\resources\\"+ mapImage.get(card.getName()));
            ImageView imageView=new ImageView(image);
            imageView.setEffect(new DropShadow());
            CardStandardSizeW=imageView.getImage().getWidth();
            CardStandardSizeH=imageView.getImage().getHeight();
            Group group=Card.cardGroup(imageView,card.getLevel(),card.getAttack(),card.getHealth());
            enemyPanel.getChildren().add(group);
        }
        for (Node image:enemyPanel.getChildren()) {
            image.setOnMouseReleased(mouseDragEvent -> {
                if(moveCard(1000,1500,700,830,mouseDragEvent)) {
                    if(client.buyCard(enemyPanel.getChildren().indexOf(image))) {
                        image.setScaleX(0.7);
                        image.setScaleY(0.7);
                        addToTeam(image);
                        CardsPanel.getChildren().add(image);
                        gold.setText(String.valueOf(Integer.parseInt(gold.getText())-3));
                    }else {
                        animation(image,new Rectangle(CardStandardSizeW, CardStandardSizeH));
                    }
                }
                image.setTranslateX(0);
                image.setTranslateY(0);
            });
        }
    }

    private boolean moveCard(double x1, double x2, double y1, double y2, MouseEvent mouseDragEvent){
        return mouseDragEvent.getSceneX() >= x1 && mouseDragEvent.getSceneX() <= x2 &&
                mouseDragEvent.getSceneY() >= y1 && mouseDragEvent.getSceneY() <= y2;
    }
    int wait=20000;
    private class ServiceFighter extends Service<Data>{

        //сервис и таймер на сервере не синхронизированы
        private ServiceFighter(){
            setOnSucceeded(e -> {
                ColorAdjust colorAdjust=new ColorAdjust(0,0.15,0,0.09);
                enemyPanelImage.setEffect(colorAdjust);
                showMessage("Начало боя!");
                enemyPanel.getChildren().clear();
                Data data=(Data) e.getSource().getValue();
                team=data.getOurTeam();
                for (GameCard card: data.getEnemyTeam()) {
                    ImageView image=new ImageView(new Image(src+mapImage.get(card.getName())));
                    image.setEffect(new DropShadow());
                    Group group=Card.cardGroup(image,card.getLevel(),card.getAttack(),card.getHealth());
                    enemyPanel.getChildren().add(group);
                }
                ourPanel.layout();
                enemyPanel.layout();
                if(team.size()>0||data.getEnemyTeam().size()>0)animationFight(data);
                else {
                    showMessage("Вербовка");
                    new ServiceFighter().start();
                    Data data1=client.getServerData();
                    setField(data1);
                }
            });
        }
        TranslateTransition tt=new TranslateTransition(Duration.seconds(3));
        TranslateTransition rt=new TranslateTransition(Duration.seconds(0.3));
        double y;

        private void animationFight(Data data) {
            parent.layout();
            final int size = data.getAttackCards().size();
            tt.setNode(new ImageView());
            tt.setOnFinished(actionEvent -> rt.play());
            rt.setOnFinished(actionEvent -> {
                Group[] g=animStrike(size,data);
                parent.setEffect(null);
                tt.setDuration(Duration.seconds(0.3));
                tt.setOnFinished(actionEvent1 -> {
                    animText(g[0],g[1]);
                    rt.play();
                });
                tt.play();
                if(data.getAttackCards().size()==0)rt.setOnFinished(actionEvent1 -> {
                    ourPanel.getChildren().removeIf(s -> Integer.parseInt(((Text) ((Group) s).getChildren().get(4)).getText()) <= 0);
                    enemyPanel.getChildren().removeIf(s -> Integer.parseInt(((Text) ((Group) s).getChildren().get(4)).getText()) <= 0);
                    if(ourPanel.getChildren().size()>0){
                        time.setFill(Color.valueOf("#42FF15"));
                        time.setText(level.getValue());
                        damageSetter(ourPanel);
                    }
                    else if(enemyPanel.getChildren().size()>0) {
                        time.setFill(Color.valueOf("#FF2626"));
                        time.setText(String.valueOf(data.getEnemyLevel()));
                        damageSetter(enemyPanel);
                    } else {
                        showMessage("Вербовка");
                        new ServiceFighter().start();
                        Data data1=client.getServerData();
                        setField(data1);
                    }
                });
            });
            tt.play();
        }

        private void damageSetter(HBox h){
            for (Node g:h.getChildren()) {
                FadeTransition ft=new FadeTransition(Duration.seconds(0.5));
                int i= (int) ((Group)g).getChildren().stream().filter
                        (s->((Group)g).getChildren().indexOf(s)>=5).count();
                ArrayList<ImageView> imageViews=new ArrayList<>();
                for (int j = 0; j < i; j++) {
                    imageViews.add((ImageView) ((Group) g).getChildren().get(j+5));
                }
                ft.setFromValue(0);
                ft.setToValue(1);
                ft.setNode(new ImageView());
                ft.setOnFinished(actionEvent -> {
                    if(imageViews.size()>0) {
                        ImageView image = imageViews.get(0);
                        imageViews.remove(0);
                        ft.setNode(image);
                        ft.play();
                        time.setText(String.valueOf(Integer.parseInt(time.getText())+1));
                    }else if(h.getChildren().indexOf(g)!=h.getChildren().size()-1){
                        ft.stop();
                    }else{
                        ft.setDuration(Duration.seconds(2));
                        ft.setNode(new ImageView());
                        ft.setOnFinished(actionEvent1 -> {
                            ft.stop();
                            if(time.getFill().equals(Color.valueOf("#FF2626"))) lives.setText(String.valueOf(Integer.parseInt(lives.getText())-Integer.parseInt(time.getText())));
                            time.setFill(new RadialGradient(
                                    0.0, -0.2385, 0.6013, 0.5189, 0.9037, true, CycleMethod.NO_CYCLE,
                                    new Stop(0.0, new Color(1.0, 0.9667, 0.0, 1.0)),
                                    new Stop(0.2988, new Color(1.0, 0.9667, 0.0, 1.0)),
                                    new Stop(0.7658, new Color(0.0, 0.0, 0.0, 1.0)),
                                    new Stop(1.0, new Color(0.0, 0.0, 0.0, 1.0))));
                            showMessage("Вербовка");
                            new ServiceFighter().start();
                            Data data1=client.getServerData();
                            setField(data1);
                        });
                        ft.play();
                    }
                });
                ft.play();
            }



        }
        private void showMessage(String text){
            message.setText(text);
            ColorAdjust colorAdjust=new ColorAdjust();
            mainPane.setEffect(colorAdjust);
            startFight.setVisible(true);
            Timeline timeline=new Timeline(new KeyFrame(Duration.millis(40),
                    actionEvent -> {
                        colorAdjust.setBrightness(colorAdjust.getBrightness() - 0.01);
                        startFight.setOpacity(startFight.getOpacity()+0.03);
                    }));
            timeline.setCycleCount(30);
            timeline.play();
            timeline.setOnFinished(actionEvent -> {
                Timeline timeline1=new Timeline(new KeyFrame(Duration.millis(40),
                        actionEvent1 -> {
                            startFight.setOpacity(startFight.getOpacity()-0.03);
                            colorAdjust.setBrightness(colorAdjust.getBrightness() +0.01);
                        }));
                timeline1.setCycleCount(30);
                timeline1.setDelay(Duration.seconds(1));
                timeline1.play();
                timeline1.setOnFinished(actionEvent1 -> startFight.setVisible(false));
            });
        }
        private void animText(Group gAt,Group gDm){
            try {
                int health1 = Integer.parseInt(((Text) gAt.getChildren().get(4)).getText());
                int health2 = Integer.parseInt(((Text) gDm.getChildren().get(4)).getText());
                int attack1 = Integer.parseInt(((Text) gAt.getChildren().get(3)).getText());
                int attack2 = Integer.parseInt(((Text) gDm.getChildren().get(3)).getText());
                ((Text) gAt.getChildren().get(4)).setText(String.valueOf(health1 - attack2));
                ((Text) gDm.getChildren().get(4)).setText(String.valueOf(health2 - attack1));
            }catch (Exception ignored) {}
        }
        private Group[] animStrike(int size,Data data) {
            try {
                y = 205;
                HBox h1 = enemyPanel;
                HBox h2 = ourPanel;
                if ((Math.floorMod((size - data.getAttackCards().size()), 2) == 0 && data.isYourStart()) | (
                        Math.floorMod((size - data.getAttackCards().size()), 2) != 0 && !data.isYourStart()
                )) {
                    y = -205;
                    h1 = ourPanel;
                    h2 = enemyPanel;
                }
                h1.getChildren().removeIf(s -> Integer.parseInt(((Text) ((Group) s).getChildren().get(4)).getText()) <= 0);
                h2.getChildren().removeIf(s -> Integer.parseInt(((Text) ((Group) s).getChildren().get(4)).getText()) <= 0);
                h1.layout();
                h2.layout();
                Group gAt = (Group) h1.getChildren().get(data.getAttackCards().get(0));
                Group gDm = (Group) h2.getChildren().get(data.getDamageCards().get(0));
                double x = gDm.getLayoutX() - gAt.getLayoutX();
                data.getAttackCards().remove(0);
                data.getDamageCards().remove(0);
                tt.setNode(gAt);
                rt.setNode(gAt);
                tt.setToX(x);
                rt.setToX(0);
                tt.setByY(y);
                rt.setByY(-y);
                tt.setDelay(Duration.seconds(1));
                Group[] g = new Group[2];
                g[0] = gAt;
                g[1] = gDm;
                return g;
            }catch (IndexOutOfBoundsException ignored){}
            return new Group[]{new Group(),new Group()};
        }

        @Override
        protected Task<Data> createTask() {
            return new Task<>() {
                @Override
                protected Data call() throws Exception {
                    time.setText(String.valueOf(wait/1000));
                    while(!time.getText().equals("0")){
                        Thread.sleep(1000);
                        time.setText(String.valueOf(Integer.parseInt(time.getText())-1));
                    }
                    wait=60000;
                    return client.receiveFight();
                }
            };
        }
    }
}