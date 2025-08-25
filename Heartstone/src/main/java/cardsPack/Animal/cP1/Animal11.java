package cardsPack.Animal.cP1;

import cardsPack.Animal.Animal;
import cardsPack.Card;
import cardsPack.GameCard;
import java.util.ArrayList;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import server.Main;

public class Animal11 extends Animal {


    public Animal11() {
        super(1, 1);
    }

    @Override
    public String getName() {
        return "Кот";
    }

    @Override
    public void specialSkill(ArrayList<GameCard> gameCards,int id){
        System.out.println("Появляется котенок");
        GameCard gameCard=new GameCard(new Animal112());
        gameCards.add(id+1,gameCard);
    }

    @Override
    public Group[] specialVisualSkill(Node node,int idSet){
        Group[] g=new Group[1];
        HBox box= (HBox) node;
        ImageView image=new ImageView(new Image(Main.path+"src\\main\\resources\\cP1\\Animal112.jpg"));
        image.setEffect(new DropShadow());
        Group group= Card.cardGroup(image,1,1,1);
        box.getChildren().add(idSet+1,group);
        g[0]=group;
        return g;
    }

    @Override
    public int getLevel() {
        return 1;
    }
}
