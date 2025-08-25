package cardsPack.Animal.cP1;

import cardsPack.Animal.Animal;

public class Animal14 extends Animal {

    public Animal14() {
        super(4, 1,true,false,false,false,false,false);
    }

    @Override
    public String getName() {
        return "Обезьяна";
    }

    @Override
    public int getLevel() {
        return 1;
    }
}