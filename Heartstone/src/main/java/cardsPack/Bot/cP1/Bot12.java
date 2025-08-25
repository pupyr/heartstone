package cardsPack.Bot.cP1;

import cardsPack.Bot.Bot;
import cardsPack.GameCard;

import java.util.ArrayList;

public class Bot12 extends Bot {

    public Bot12() {
        super(2, 1,false,false,false,false,false,true);
    }

    @Override
    public String getName() {
        return "Микромумия";
    }

    @Override
    public int getLevel() {
        return 1;
    }

    @Override
    public void specialCheckBefore(int id,ArrayList<GameCard> radiant,ArrayList<GameCard> dire){
        int idBuff=(int) (Math.random()* radiant.size()-0.5);
        if(idBuff==id)specialCheckBefore(id,radiant,dire);
        else radiant.get(idBuff).getCard().setAttack(radiant.get(idBuff).getCard().getAttack()+1);
    }
}
