package cardsPack.Animal.cP1;

import cardsPack.Animal.Animal;
import cardsPack.GameCard;

import java.util.ArrayList;

public class Animal22 extends Animal {

    public Animal22() {
        super(2, 2);
    }

    @Override
    public String getName() {
        return "Гиена";
    }

    @Override
    public void specialCheckAfter(ArrayList<GameCard> gameCards, GameCard gameCard){
        /*if(gameCard.getHealth()<=0)gameCard.setHealth(gameCard.getHealth()-1);
        for (GameCard card:gameCards) {
            if(card.getCard().getType().equals("animal")&&card.getHealth()<=0){
                gameCard.setAttack(gameCard.getAttack()+2);
                gameCard.setHealth(gameCard.getHealth()+1);
            }
        }*/
    }

    @Override
    public int getLevel() {
        return 1;
    }
}
