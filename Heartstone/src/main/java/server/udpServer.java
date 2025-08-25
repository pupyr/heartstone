package server;

import Controller.Arena;
import Controller.Tawerna;
import Controller.Team;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.util.ArrayList;
import java.util.Objects;

public class udpServer {

    Arena arena=Arena.getInstance();
    ByteBuffer buf;
    int port = 7677;
    DatagramChannel dc,dcBind;
    SocketAddress adr;

    private static udpServer server;
    private udpServer() {
        adr = new InetSocketAddress(port);
        try {
            dc = DatagramChannel.open();
            dcBind=dc.bind(adr);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static udpServer getServ(){
        if(server==null) server=new udpServer();
        return server;
    }

    public Data addUser(){
        try {
            buf =ByteBuffer.allocate(10000);
            adr=dc.receive(buf);
            System.out.println(adr);
            Data data=Data.getInstance().byteToData(buf.array());
            data.setAdr(adr);
            System.out.println("Пользователь "+data.getName()+" добавлен");
            return data;
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }


    public void sendCards(Data data){
        try {
            SocketAddress adr=data.getAdr();
            ByteBuffer buf=data.dataToByte();
            dc.send(buf,adr);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void receive(){
        try {
            buf=ByteBuffer.allocate(10000);
            adr=dc.receive(buf);
            Data data=Data.getInstance().byteToData(buf.array());
            Team team = null;
            if(arena.getRadiant().getAdr().equals(adr))team=arena.getRadiant();
            else if(arena.getDire().getAdr().equals(adr))team=arena.getDire();
            if(data.getBuy()>-1) sendAnswer(Objects.requireNonNull(team).buy(data.getBuy()),adr);
            if(data.getSet()>-1) sendAnswer(Objects.requireNonNull(team).set(data.getSet(),data.getIdSet()),adr);
            if(data.getSold()>-1)sendAnswer(Objects.requireNonNull(team).sold(data.getSold()),adr);
            if(data.isRefresh())sendRefresh(Objects.requireNonNull(team).refreshCards(),adr);
            if(data.isLevelup())sendAnswer(Objects.requireNonNull(team).levelUpdate(),adr);
            if(data.isFreeze())sendAnswer(Objects.requireNonNull(team).freeze(),adr);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void sendAnswer(boolean b,SocketAddress adr){
        Data data=new Data();
        data.setAnswer(b);
        try {
            dc.send(data.dataToByte(),adr);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void sendRefresh(Data data,SocketAddress adr){
        try {
            dc.send(data.dataToByte(),adr);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void sendFight(SocketAddress adr,Team ourTeam,Team enemyTeam,boolean b, ArrayList<Integer> attackCards,ArrayList<Integer> damageCards) {
        Data data = new Data();
        data.setYourStart(b);
        data.setAttackCards(attackCards);
        data.setDamageCards(damageCards);
        data.setEnemyTeam(enemyTeam.getReadyTeam());
        data.setEnemyLevel(enemyTeam.getLevel());
        data.setCards(Tawerna.getCards(ourTeam.getLevel()));
        data.setOurTeam(ourTeam.getReadyTeam());
        try {
            dc.send(data.dataToByte(), adr);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
