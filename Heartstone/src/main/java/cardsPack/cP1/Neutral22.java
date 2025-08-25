package cardsPack.cP1;

import cardsPack.Card;

public class Neutral22 extends Card {

    public Neutral22() {
        super(2, 2);
    }

    @Override
    public String getName() {
        return "Суровая официантка";
    }

    @Override
    public int getLevel() {
        return 1;
    }
}