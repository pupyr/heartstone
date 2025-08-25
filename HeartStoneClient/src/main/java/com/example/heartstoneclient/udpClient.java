package com.example.heartstoneclient;

import server.Data;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;

public class udpClient {

    InetSocketAddress adr;
    int port=7677;
    DatagramChannel dc;
    ByteBuffer buf=ByteBuffer.wrap(new byte[]{});

    private static udpClient client;

    public static udpClient getClient(){
        if(client==null)client=new udpClient();
        return client;
    }

    private udpClient(){
        try {
            adr = new InetSocketAddress(InetAddress.getLocalHost() ,port);
            dc=DatagramChannel.open();
            dc.connect(adr);
        } catch (IOException e) {
        throw new RuntimeException(e);
    }
    }

    void registration(Data data){
        try {
            buf=ByteBuffer.allocate(10000);
            buf= data.dataToByte();
            dc.send(buf,adr);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }




    public Data getServerData(){
        buf=ByteBuffer.allocate(10000);
        try {
            dc.receive(buf);
            return Data.getInstance().byteToData(buf.array());
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private boolean question(Data data){
        try {
            dc.send(data.dataToByte(),adr);
            buf=ByteBuffer.allocate(10000);
            dc.receive(buf);
            data=Data.getInstance().byteToData(buf.array());
            if(data.isAnswer())return true;
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    private Data questionWithData(Data data){
        try {
            dc.send(data.dataToByte(),adr);
            buf=ByteBuffer.allocate(10000);
            dc.receive(buf);
            data=Data.getInstance().byteToData(buf.array());
            if(data.isAnswer())return data;
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return new Data();
    }

    public boolean buyCard(int i){
        Data data=new Data();
        data.setBuy(i);
        return question(data);
    }

    public boolean setCard(int i,int id){
        Data data=new Data();
        data.setSet(i);
        data.setIdSet(id);
        return question(data);
    }

    public boolean soldCard(int i){
        Data data=new Data();
        data.setSold(i);
        return question(data);
    }

    public Data refreshCards(){
        Data data=new Data();
        data.setRefresh(true);
        return questionWithData(data);
    }

    public boolean levelUp(){
        Data data=new Data();
        data.setLevelup(true);
        return question(data);
    }

    public boolean freeze(){
        Data data=new Data();
        data.setFreeze(true);
        return question(data);
    }

    public Data receiveFight(){
        buf=ByteBuffer.allocate(10000);
        try {
            dc.receive(buf);
            return Data.getInstance().byteToData(buf.array());
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


    }
}
