package cardsPack.cP1;

import cardsPack.Card;

public class Pig12 extends Card {

    public Pig12() {
        super(2, 1);
    }

    @Override
    public String getName() {
        return "Загорающий свинобраз";
    }

    @Override
    public int getLevel() {
        return 1;
    }
}