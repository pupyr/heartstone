package cardsPack.Bot;

import cardsPack.Card;

public abstract class Bot extends Card {

    public Bot(int health, int attack, boolean agr, boolean angel, boolean kill, boolean dd, boolean death, boolean reborn) {
        super(health, attack, agr, angel, kill, dd, death, reborn);
    }

    public Bot(int health, int attack) {
        super(health, attack);
    }

    public String getType(){return "bot";}
}
