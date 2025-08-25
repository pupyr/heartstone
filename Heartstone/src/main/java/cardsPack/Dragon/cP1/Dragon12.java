package cardsPack.Dragon.cP1;

import cardsPack.Dragon.Dragon;
import cardsPack.GameCard;

import java.util.ArrayList;

public class Dragon12 extends Dragon {

    public Dragon12() {
        super(2, 1);
    }

    @Override
    public String getName() {
        return "Красный дракончик";
    }

    @Override
    public void specialCheckBefore(int id,ArrayList<GameCard> radiant,ArrayList<GameCard> dire){
        if(dire.size()>0) {
            int i = 0;
            for (GameCard card : radiant) {
                if (card.getType().equals("dragon")) i++;
            }
            int idAttack = (int) (Math.random() * dire.size() - 0.5);
            System.out.println(getName() + " стреляет " + i + " урона в " + dire.get(idAttack).getName());
            dire.get(idAttack).damage(i);
        }
    }

    @Override
    public int getLevel() {
        return 1;
    }
}
