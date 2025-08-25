package cardsPack.Demon.cP1;

import cardsPack.Demon.Demon;
import cardsPack.GameCard;

import java.util.ArrayList;

public class Demon11 extends Demon {

    public Demon11() {
        super(1, 1,false,false,false,false,true,false);
    }

    @Override
    public String getName() {
        return "Мерзкий бес";
    }

    @Override
    public boolean deathSkill(int i,ArrayList<GameCard> radiant, ArrayList<GameCard> dire, GameCard gameCard){
        System.out.println("Появляются 2 беса");
        radiant.add(i,new GameCard(new Demon112()));
        radiant.add(i,new GameCard(new Demon112()));
        return true;
    }

    @Override
    public int getLevel() {
        return 1;
    }
}