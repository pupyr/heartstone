package cardsPack.Animal;

import cardsPack.Card;

public abstract class Animal extends Card {

    public Animal(int health, int attack, boolean agr, boolean angel, boolean kill, boolean dd, boolean death, boolean reborn) {
        super(health, attack, agr, angel, kill, dd, death, reborn);
    }

    public Animal(int health, int attack) {
        super(health, attack);
    }

    public String getType(){return "animal";}
}
