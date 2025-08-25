package Controller;

import cardsPack.Card;
import cardsPack.GameCard;
import server.Data;
import server.udpServer;
import java.net.SocketAddress;
import java.util.ArrayList;

public class Team {

    private SocketAddress adr;
    private String name;
    private int tawernaCost=5;
    private int level=1;
    private int gold=3;
    private int lives=40;

    boolean freeze;
    private final ArrayList<Card> team=new ArrayList<>();
    private final ArrayList<GameCard> readyTeam=new ArrayList<>();
    private ArrayList<GameCard> gameTeam=new ArrayList<>();

    private ArrayList<Card> buyTeam=new ArrayList<>();

    public Team(){}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SocketAddress getAdr() {
        return adr;
    }

    public void setAdr(SocketAddress adr) {
        this.adr = adr;
    }

    public int getTawernaCost() {
        return tawernaCost;
    }

    public void setTawernaCost(int tawernaCost) {
        this.tawernaCost = tawernaCost;
    }

    public int getLevel() {
        return level;
    }
    public void setGold(int gold) {
        this.gold = gold;
    }

    public void setGameTeam(){
        this.gameTeam=new ArrayList<>();
        for (GameCard card:getReadyTeam()) {
            this.gameTeam.add(new GameCard(card));
        }
    }

    public ArrayList<GameCard> getGameTeam() {
        return gameTeam;
    }

    public ArrayList<GameCard> getReadyTeam() {
        return readyTeam;
    }

    public int getLives() {
        return lives;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }



    public void startRound(){
        ArrayList<Card> buy=Tawerna.getCards(level);
        if(!freeze)buyTeam=buy;
        else {
            freeze=false;
            while(buyTeam.size()<buy.size()){
                buyTeam.add(buy.get(0));
                buy.remove(0);
            }
        }
        Data data=new Data();
        data.setAdr(getAdr());
        data.setCards(buyTeam);
        udpServer server=udpServer.getServ();
        server.sendCards(data);
    }

    public boolean freeze(){
        freeze=!freeze;
        return freeze;
    }
    public boolean levelUpdate(){
        if(gold<tawernaCost) return false;
        else {
            level++;
            gold -= tawernaCost;
            tawernaCost = 6;
            return true;
        }
    }
    public boolean buy(int j){
        if (gold < 3) {
            System.out.println("Недостаточно монет");
        } else if(team.size()>=10){
            System.out.println("Нет места в команде");
        }
        else {
            System.out.println("Куплен " + buyTeam.get(j).getName());
            team.add(buyTeam.get(j));
            Tawerna.deleteCardFromTawerna(buyTeam.get(j));
            buyTeam.remove(j);
            gold -= 3;
            return true;
        }
        return false;
    }
    public boolean set(int i,int id){
        if(readyTeam.size()<7) {
            System.out.println("Выбран "+ team.get(i).getName());
            GameCard gameCard = new GameCard(team.get(i));
            readyTeam.add(id, gameCard);
            team.get(i).specialSkill(readyTeam,i);
            team.remove(i);
            return true;
        }
        else System.out.println("Нет места на арене");
        return false;
    }

    public boolean sold(int i){
        System.out.println("Продан " + readyTeam.get(i).getName());
        Card card=readyTeam.get(i).getCard();
        if(card.isCanBuyTawerna())Tawerna.addCardToTawerna(card);
        readyTeam.remove(i);
        gold++;
        return true;
    }

    public Data refreshCards(){
        Data data=new Data();
        data.setAnswer(gold>0);
        if(gold>0)gold--;
        buyTeam=Tawerna.getCards(level);
        data.setCards(buyTeam);
        return data;
    }

    public void startBattle(ArrayList<GameCard> enemy){
        int i=0;
        for (GameCard team: gameTeam) {
            team.getCard().specialCheckBefore(i,gameTeam,enemy);
            i++;
        }
    }

    public void checkTeam(){
        for (GameCard team: gameTeam) {
            team.getCard().specialCheckAfter(gameTeam,team);
        }
    }

}
