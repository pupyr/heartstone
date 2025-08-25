package cardsPack;

import java.util.ArrayList;

public class GameCard extends Card{
    public GameCard(Card card) {
        super(card.getHealth(), card.getAttack(), card.isAgr(), card.isAngel(), card.isKill(), card.isDd(), card.isDeath(), card.isReborn());
        this.card = card;
    }

    private final boolean[] skills=new boolean[6]; //1-ne pererogdalsca,0-pererogdalca


    public boolean isSkill(int i) {
        return !skills[i];
    }

    public void setSkill(boolean skill,int i) {
        skills[i]=skill;
    }

    private Card card;

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public void damage(GameCard card){
        if(isAngel()&& isSkill(1)){
            System.out.println("У "+getCard().getName()+" сработал божественный щит");
            setSkill(true,1);
        }else setHealth(getHealth()-card.getAttack());
        if(card.isAngel()&& card.isSkill(1)){
            System.out.println("У "+card.getCard().getName()+" сработал божественный щит");
            card.setSkill(true,1);
        }else card.setHealth(card.getHealth()-getAttack());
    }

    public void damage(int i){
        if(isAngel()&& isSkill(1)){
            System.out.println("У "+getCard().getName()+" сработал божественный щит");
            setSkill(true,1);
        }else setHealth(getHealth()-i);
    }

    @Override
    public String getName(){return card.getName();}

    @Override
    public boolean deathSkill(int idDeath,ArrayList<GameCard> radiant, ArrayList<GameCard> dire, GameCard gameCard){
        return card.deathSkill(idDeath,radiant,dire,this);
    }

    @Override
    public void specialCheckAfter(ArrayList<GameCard> gameCards, GameCard gameCard){
        getCard().specialCheckAfter(gameCards,gameCard);
    }
    @Override
    public String getType(){return card.getType();}

    @Override
    public int getLevel(){return card.getLevel();}
}
