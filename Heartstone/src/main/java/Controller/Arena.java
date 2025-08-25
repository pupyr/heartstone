package Controller;

import cardsPack.GameCard;
import server.udpServer;

import java.util.ArrayList;
import java.util.Iterator;
public class Arena {
    int round=0;
    int iw;
    int ib;

    private static Arena Instance;

    public static Arena getInstance(){
        if(Instance==null)Instance=new Arena();
        return Instance;
    }

    private ArrayList<Integer> attackCards;
    private ArrayList<Integer> damageCards;
    private Team radiant;
    private Team dire;

    public Team getRadiant() {
        return radiant;
    }

    public Team getDire() {
        return dire;
    }

    public void setRadiant(Team radiant) {
        this.radiant = radiant;
    }

    public void setDire(Team dire) {
        this.dire = dire;
    }
    //реализовать нормальную иерархию для карт, чтобы, например, в specialCheckAfter не передавать себя же

    private int wait=20000;
    public void readyForFight(Team radiant,Team dire){
        radiant.startRound();
        dire.startRound();
        try {
            Thread.sleep(wait);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        round++;
        prepareTeam(radiant);
        prepareTeam(dire);

        fight(radiant, dire);
    }

    private void prepareTeam(Team team){
        team.setGold(3+round);
        if(team.getTawernaCost()>0)team.setTawernaCost(team.getTawernaCost()-1);
        team.setGameTeam();
    }
    public void fight(Team cards1,Team cards2){
        attackCards=new ArrayList<>();
        damageCards=new ArrayList<>();
        String card1S;
        String card2S;
        Team white;
        Team black;
        if(Math.round(Math.random())==0) {
            System.out.println("Начинают "+cards1.getName());
            white=cards1;
            black=cards2;
            card1S=cards1.getName();
            card2S=cards2.getName();
        }else{
            System.out.println("Начинают "+cards2.getName());
            white=cards2;
            black=cards1;
            card2S=cards2.getName();
            card1S=cards1.getName();
        }

        iw = 0;
        ib=0;

        white.startBattle(black.getGameTeam());
        black.startBattle(white.getGameTeam());
        removeFromArena(white,black,0,iw);
        removeFromArena(black,white,0,ib);
        while (white.getGameTeam().size() > 0 && black.getGameTeam().size() > 0) {
            attack(Math.floorMod(iw, white.getGameTeam().size()), white, black);
            iw+=1;
            if(white.getGameTeam().size() > 0 && black.getGameTeam().size() > 0) {
                attack(Math.floorMod(ib, black.getGameTeam().size()), black, white);
                ib+=1;
            }
        }
        int i=0;
        if(white.getGameTeam().size() > 0) {
            System.out.println(card1S+" победили");
            for (GameCard card:white.getGameTeam()) {
                i+=card.getLevel();
            }black.setLives(black.getLives()-i-black.getLevel());
        }
        else if(black.getGameTeam().size() > 0) {
            System.out.println(card2S+" победили");
            for (GameCard card:black.getGameTeam()) {
                i+=card.getLevel();
            }white.setLives(white.getLives()-i-white.getLevel());
        }
        else System.out.println("Ничья");
        System.out.println(card1S+" имеют "+white.getLives()+" здоровья");
        System.out.println(card2S+" имеют "+black.getLives()+" здоровья");
        udpServer server=udpServer.getServ();
        server.sendFight(white.getAdr(),white,black, true,attackCards,damageCards);
        server.sendFight(black.getAdr(),black,white, false,attackCards,damageCards);
        wait=60000;
        if(white.getLives()>0&&black.getLives()>0) readyForFight(white,black);
        else System.out.println("Конец игры");
    }

    private void attack(int idCard,Team white,Team black){
        int idAttack=checkAgr(black);
        attackCards.add(idCard);
        damageCards.add(idAttack);
        System.out.println(white.getGameTeam().get(idCard).getName()+" атакует "+black.getGameTeam().get(idAttack).getName());
        black.getGameTeam().get(idAttack).damage(white.getGameTeam().get(Math.floorMod(idCard,white.getGameTeam().size())));
        white.checkTeam();
        black.checkTeam();
        removeFromArena(white,black,idCard,iw);
        removeFromArena(black,white,idCard,ib);
    }

    private int checkAgr(Team black){
        int idAttack;
        ArrayList<Integer> list=new ArrayList<>();
        for (int i=0;i<black.getGameTeam().size();i++) {
            if(black.getGameTeam().get(i).isAgr())list.add(i);
        }
        if(list.size()==0) idAttack=(int) Math.round(Math.random()*black.getGameTeam().size()-0.5);
        else idAttack= list.get((int) Math.round(Math.random()*list.size()-0.5));
        return idAttack;
    }

    private void removeFromArena(Team team,Team enemy,int idCard,int i){
        Iterator<GameCard> iterator= team.getGameTeam().iterator();
        int id=0;
        while(iterator.hasNext()) {
            GameCard thisCard=iterator.next();
            if(thisCard.getHealth()<=0){
                if(thisCard.isReborn()&& thisCard.isSkill(5)) {
                    System.out.println(thisCard.getName()+" восстает");
                    thisCard.setSkill(true,5);
                    thisCard.setHealth(1);
                    thisCard.setAttack(thisCard.getCard().getAttack());
                }else{
                    if (team.getGameTeam().indexOf(thisCard) <= idCard) i -= 1;
                    iterator.remove();
                    if(thisCard.getCard().deathSkill(id,team.getGameTeam(),enemy.getGameTeam(),thisCard))iterator=team.getGameTeam().iterator();
                }
            }
            id++;
        }
    }

}
