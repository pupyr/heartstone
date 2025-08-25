package cardsPack;

import java.io.Serializable;
import java.util.ArrayList;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.InnerShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import server.Main;

public class Card implements Serializable {

    static double CardStandardSizeH=190;
    static double CardStandardSizeW=155;


    public Card(int health, int attack, boolean agr, boolean angel, boolean kill, boolean dd, boolean death, boolean reborn) {
        this.health = health;
        this.attack = attack;
        this.agr = agr;
        this.angel = angel;
        this.kill = kill;
        this.dd = dd;
        this.death = death;
        this.reborn = reborn;
    }

    public Card(int health, int attack){
        this.health=health;
        this.attack=attack;
    }
    private int health;
    private int attack;


    public boolean isCanBuyTawerna() {
        return true;
    }

    public String getName() {return null;}

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public boolean isAgr() {
        return agr;
    }

    public void setAgr(boolean agr) {
        this.agr = agr;
    }

    public boolean isAngel() {
        return angel;
    }

    public void setAngel(boolean angel) {
        this.angel = angel;
    }

    public boolean isKill() {
        return kill;
    }

    public void setKill(boolean kill) {
        this.kill = kill;
    }

    public boolean isDd() {
        return dd;
    }

    public void setDd(boolean dd) {
        this.dd = dd;
    }

    public boolean isDeath() {
        return death;
    }

    public void setDeath(boolean death) {
        this.death = death;
    }

    public boolean isReborn() {
        return reborn;
    }

    public void setReborn(boolean reborn) {
        this.reborn = reborn;
    }

    private int level;
    private boolean agr; //provokacia
    private boolean  angel; //bogestvennii schit
    private boolean kill; //yad
    private boolean dd; //neistovstvo vetra
    private boolean death; //predsmertnii hrip
    private boolean reborn; //pererogdenie

    public void specialSkill(ArrayList<GameCard> gameCards, int i){}

    public Group[] specialVisualSkill(Node node,int idSet){return null;}

    public void specialCheckAfter(ArrayList<GameCard> gameCards, GameCard gameCard){}

    public void specialCheckBefore(int id,ArrayList<GameCard> radiant,ArrayList<GameCard> dire){}

    public boolean deathSkill(int idDeath,ArrayList<GameCard> radiant, ArrayList<GameCard> dire,GameCard gameCard){
        return false;}

    public String getType() {return null;}

    public int getLevel() {
        return level;
    }
    static double x;
    static double y;
    public static Group cardGroup(ImageView image,int level, int attack, int health){
        Text textAttack=new Text(String.valueOf(attack));
        textOption(textAttack);
        Text textHealth=new Text(String.valueOf(health));
        textOption(textHealth);
        Image imageStat=new Image(Main.path+"src\\main\\resources\\pngwing.com (22).png");
        ImageView imageAttack=new ImageView(imageStat);
        ImageView imageHealth=new ImageView(imageStat);

        imageAttack.setEffect(new ColorAdjust(-0.3,0.2,-0.3,0.3));
        imageHealth.setEffect(new ColorAdjust(-0.7,0.2,-0.3,0.3));

        imageAttack.setY((CardStandardSizeH-27)*image.getScaleY());
        imageHealth.setY((CardStandardSizeH-27)*image.getScaleY());
        imageHealth.setX((CardStandardSizeW-35)*image.getScaleX());
        textAttack.setY((CardStandardSizeH+3)*image.getScaleY());
        textAttack.setX(11);
        textHealth.setY((CardStandardSizeH+3)*image.getScaleY());
        textHealth.setX((CardStandardSizeW-23)*image.getScaleX());

        ImageView[] stars=new ImageView[level];
        int X=0;
        int Y=0;
        for (int i = 0; i < level; i++) {
            ImageView imageView=new ImageView(new Image(Main.path+"src\\main\\resources\\pngwing.com (25).png"));
            imageView.setOpacity(0);
            imageView.setX(X);
            imageView.setY(Y);
            X+=25;
            Y+=25;
            DropShadow ds=new DropShadow();
            ds.setSpread(2);
            ds.setHeight(3);
            ds.setWidth(3);
            imageView.setEffect(ds);
            stars[i]=imageView;
        }

        Group group=new Group();
        group.getChildren().addAll(image,imageAttack,imageHealth,textAttack,textHealth);
        group.getChildren().addAll(stars);


        group.setOnMousePressed(mouseEvent -> {
            x=mouseEvent.getSceneX();
            y=mouseEvent.getSceneY();
        });
        group.setOnMouseDragged(mouseEvent -> {
            group.setTranslateX(mouseEvent.getSceneX()-x);
            group.setTranslateY(mouseEvent.getSceneY()-y);
        });

        return group;
    }

    public static void textOption(Text text){
        LinearGradient paint = new LinearGradient(
                0.0, 0.8636, 0.3674, 0.2159, true, CycleMethod.NO_CYCLE,
                new Stop(0.0, new Color(0.3895, 0.3837, 0.3837, 1.0)),
                new Stop(0.0067, new Color(0.3895, 0.3837, 0.3837, 1.0)),
                new Stop(1.0, new Color(1.0, 1.0, 1.0, 1.0)));
        text.setFill(paint);
        text.setFont(Font.font("Arial",28));
        InnerShadow innerShadow=new InnerShadow(BlurType.ONE_PASS_BOX,Color.BLACK,2,0.1,0,0);
        DropShadow shadow=new DropShadow(17,Color.BLACK);
        shadow.setWidth(35);
        shadow.setHeight(35);
        shadow.setSpread(0.7);
        shadow.setHeight(17);
        shadow.setWidth(17);
        innerShadow.setHeight(5);
        innerShadow.setWidth(5);
        text.setEffect(innerShadow);
        text.setEffect(shadow);
    }
}
