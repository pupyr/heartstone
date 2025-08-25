package cardsPack.Demon;

import cardsPack.Card;

public abstract class Demon extends Card {
    public Demon(int health, int attack, boolean agr, boolean angel, boolean kill, boolean dd, boolean death, boolean reborn) {
        super(health, attack, agr, angel, kill, dd, death, reborn);
    }

    public Demon(int health, int attack) {
        super(health, attack);
    }

    public String getType(){return "demon";}
}
