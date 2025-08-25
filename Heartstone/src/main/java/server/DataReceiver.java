package server;

public class DataReceiver extends Thread{

    @Override
    public void run(){
        while (true) {
            udpServer server = udpServer.getServ();
            server.receive();
        }
    }
}
