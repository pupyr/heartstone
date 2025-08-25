package cardsPack.Animal.cP2;

import cardsPack.Animal.Animal;

public class Animal32 extends Animal {

    public Animal32() {
        super(2, 3);
    }

    @Override
    public String getName(){return "Бешеный завролиск";}

    @Override
    public int getLevel() {
        return 2;
    }
}
