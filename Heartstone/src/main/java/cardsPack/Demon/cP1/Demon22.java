package cardsPack.Demon.cP1;

import cardsPack.Demon.Demon;
import cardsPack.GameCard;

import java.util.ArrayList;

public class Demon22 extends Demon {

    public Demon22() {
        super(2, 2);
    }

    @Override
    public String getName() {
        return "Пройдоха";
    }

    @Override
    public boolean deathSkill(int i, ArrayList<GameCard> radiant, ArrayList<GameCard> dire, GameCard gameCard){
        /*if(radiant.size()>0) {
            int id = (int) Math.round(Math.random() * radiant.size() - 0.5);
            int health = gameCard.getCard().getHealth();
            System.out.println(radiant.get(id).getName() + " получает +" + health + " к здоровью");
            radiant.get(id).setHealth(getHealth() + health);
        }*/
        return true;
    }

    @Override
    public int getLevel() {
        return 1;
    }
}
