package cardsPack.Animal.cP1;

import cardsPack.Animal.Animal;

public class Animal112 extends Animal {

    private boolean canBuyTawerna;

    public Animal112() {
        super(1, 1);
    }

    @Override
    public String getName() {
        return "Котенок";
    }

    @Override
    public int getLevel() {
        return 1;
    }

    @Override
    public boolean isCanBuyTawerna() {
        return false;
    }
}