package server;

import Controller.Arena;
import Controller.Team;

import java.io.File;
import java.util.Objects;

public class Main{

    static File currentDirFile = new File(".");
    public static String cur_dir = currentDirFile.getAbsolutePath();
    public static String path = "";//"C:\\Users\\Олег\\Desktop\\HeartStoneClient\\";

    public static void main(String[] args) {

        String[] mass = cur_dir.split("\\\\");
        for(String str: mass)
            if(!Objects.equals(str, ".")) path=path+str+"\\\\";
            else path = path+"..\\HeartstoneClient\\";
        udpServer server = udpServer.getServ();
        Arena arena = Arena.getInstance();

        Team radiant = new Team();
        Data data = server.addUser();
        radiant.setAdr(data.getAdr());
        radiant.setName(data.getName());
        arena.setRadiant(radiant);

        Team dire = new Team();
        Data data1 = server.addUser();
        dire.setAdr(data1.getAdr());
        dire.setName(data1.getName());
        arena.setDire(dire);

        Thread thread = new DataReceiver();
        thread.start();

        arena.readyForFight(radiant, dire);
    }
}