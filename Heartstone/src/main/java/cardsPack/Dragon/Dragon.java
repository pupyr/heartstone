package cardsPack.Dragon;

import cardsPack.Card;

public abstract class Dragon extends Card {
    public Dragon(int health, int attack, boolean agr, boolean angel, boolean kill, boolean dd, boolean death, boolean reborn) {
        super(health, attack, agr, angel, kill, dd, death, reborn);
    }

    public Dragon(int health, int attack) {
        super(health, attack);
    }

    @Override
    public String getType(){return "dragon";}
}
