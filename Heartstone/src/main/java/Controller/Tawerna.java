package Controller;

import cardsPack.*;
import cardsPack.Animal.cP1.Animal11;
import cardsPack.Animal.cP1.Animal14;
import cardsPack.Animal.cP1.Animal22;
import cardsPack.Animal.cP2.Animal32;
import cardsPack.Bot.cP1.Bot12;
import cardsPack.Demon.cP1.Demon11;
import cardsPack.Demon.cP1.Demon22;
import cardsPack.Dragon.cP1.Dragon12;

import java.util.*;

public class Tawerna {
    private static final ArrayList<Card> list1=new ArrayList<>(){{
        add(new Animal11());
        add(new Animal14());
        add(new Animal22());
        add(new Animal11());
        add(new Animal14());
        add(new Animal22());
        add(new Animal11());
        add(new Animal14());
        add(new Animal22());
        /*add(new Animal11());
        add(new Animal14());
        add(new Animal22());
        add(new Animal11());
        add(new Animal14());
        add(new Animal22());*/
        //add(new Bot12());
        //add(new Bot12());
        //add(new Bot21());
        //add(new Demon11());
        add(new Demon22());
        add(new Demon22());
        add(new Demon22());
        //add(new Dragon12());
        //add(new Dragon12());
        /*add(new Element14());
        add(new Element22());
        add(new Element54());
        add(new Murlock23());
        add(new Murlock14());
        add(new Naga13());
        add(new Naga31());
        add(new Neutral13());
        add(new Neutral22());
        add(new Pig12());
        add(new Pig31());
        add(new Pirate22());
        add(new Pirate31());*/
    }};

    private static final ArrayList<Card> list2=new ArrayList<>(){{
        add(new Animal32());
        add(new Animal32());
        add(new Animal32());
    }};

    private static final LinkedHashMap<Integer,ArrayList<Card>> map=new LinkedHashMap<>(){{
        put(1,list1);
        put(2,list2);
    }};

    public static ArrayList<Card> getCards(int i){
        ArrayList<Card> list=new ArrayList<>();
        int j=i+2;
        while(i>0){
            list.addAll(map.get(i));
            i--;
        }
        Collections.shuffle(list);
        ArrayList<Card> listRes=new ArrayList<>();
        if(list.size()>=j) {
            while (j > 0) {
                listRes.add(list.get(j-1));
                j--;
            }
        }else System.out.println("Нет карт в колоде");
        return listRes;
    }

    public static void deleteCardFromTawerna(Card card){
        list1.remove(card);
    }

    public static void addCardToTawerna(Card card){map.get(card.getLevel()).add(card);}

}
