package cardsPack.cP1;

import cardsPack.Card;

public class Neutral13 extends Card {

    public Neutral13() {
        super(3, 1);
    }

    @Override
    public String getName() {
        return "Заклинатель гнева";
    }

    @Override
    public int getLevel() {
        return 1;
    }
}