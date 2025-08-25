package server;

import cardsPack.Card;
import cardsPack.GameCard;
import java.io.*;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.util.ArrayList;

public class Data implements Serializable {

    private boolean answer;

    private SocketAddress adr;

    private ArrayList<Card> cards;
    private ArrayList<Integer> attackCards;
    private ArrayList<Integer> damageCards;
    private ArrayList<GameCard> ourTeam;
    private ArrayList<GameCard> enemyTeam;
    private boolean yourStart;

    private int buy=-1;
    private int set=-1;
    private int sold=-1;
    private int idSet=-1;
    private boolean refresh;
    private boolean levelup;
    private int enemyLevel;

    private boolean freeze;

    public boolean isFreeze() {
        return freeze;
    }

    public void setFreeze(boolean freeze) {
        this.freeze = freeze;
    }

    public int getEnemyLevel() {
        return enemyLevel;
    }

    public void setEnemyLevel(int enemyLevel) {
        this.enemyLevel = enemyLevel;
    }

    public boolean isLevelup() {
        return levelup;
    }

    public void setLevelup(boolean levelup) {
        this.levelup = levelup;
    }

    public boolean isRefresh() {
        return refresh;
    }

    public void setRefresh(boolean refresh) {
        this.refresh = refresh;
    }

    public int getIdSet() {
        return idSet;
    }

    public void setIdSet(int idSet) {
        this.idSet = idSet;
    }

    public ArrayList<GameCard> getOurTeam() {
        return ourTeam;
    }

    public void setOurTeam(ArrayList<GameCard> ourTeam) {
        this.ourTeam = ourTeam;
    }

    public ArrayList<GameCard> getEnemyTeam() {
        return enemyTeam;
    }

    public void setEnemyTeam(ArrayList<GameCard> enemyTeam) {
        this.enemyTeam = enemyTeam;
    }

    public ArrayList<Integer> getAttackCards() {
        return attackCards;
    }

    public void setAttackCards(ArrayList<Integer> attackCards) {
        this.attackCards = attackCards;
    }

    public ArrayList<Integer> getDamageCards() {
        return damageCards;
    }

    public void setDamageCards(ArrayList<Integer> damageCards) {
        this.damageCards = damageCards;
    }

    public boolean isYourStart() {
        return yourStart;
    }

    public void setYourStart(boolean yourStart) {
        this.yourStart = yourStart;
    }

    public int getSold() {
        return sold;
    }

    public void setSold(int sold) {
        this.sold = sold;
    }

    public boolean isAnswer() {
        return answer;
    }

    public void setAnswer(boolean answer) {
        this.answer = answer;
    }

    public int getBuy() {
        return buy;
    }

    public void setBuy(int buy) {
        this.buy = buy;
    }

    public int getSet() {
        return set;
    }

    public void setSet(int set) {
        this.set = set;
    }

    public ArrayList<Card> getCards() {
        return cards;
    }

    public void setCards(ArrayList<Card> cards) {
        this.cards = cards;
    }

    public SocketAddress getAdr() {
        return adr;
    }

    public void setAdr(SocketAddress adr) {
        this.adr = adr;
    }

    private String name;

    public Data(String name) {
        this.name = name;
    }

    public Data(){}

    public String getName() {
        return name;
    }
    private static Data Instance;
    public static Data getInstance() {
        if (Instance == null) {
            Instance = new Data();
        }
        return Instance;
    }

    public synchronized Data byteToData(byte[] bytes) throws IOException, ClassNotFoundException {
        try(ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream)){
            return (Data) objectInputStream.readObject();}catch (IOException e){
            e.printStackTrace();
            System.exit(0);
        }
        return new Data();
    }
    public synchronized ByteBuffer dataToByte() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream=new ByteArrayOutputStream();
        ObjectOutputStream out=new ObjectOutputStream(byteArrayOutputStream);
        out.writeObject(this);
        ByteBuffer content=ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
        byteArrayOutputStream.flush();
        byteArrayOutputStream.close();
        out.flush();
        out.close();
        return content;
    }

    @Override
    public String toString(){
        return this.isAnswer()+"\n"+
                this.getName()+"\n"+
                this.getAttackCards()+"\n"+
                this.getDamageCards()+"\n"+
                this.getBuy()+"\n"+
                this.getSet()+"\n"+
                this.getSold()+"\n"+
                this.getAdr()+"\n\n";
    }


}
