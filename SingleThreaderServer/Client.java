package SingleThreaderServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public void runClient() throws UnknownHostException, IOException{
        int port = 8080;
        InetAddress address = InetAddress.getLocalHost();
        System.out.println("address of server is " + address);
        Socket socket = new Socket(address, port);
        PrintWriter toServer = new PrintWriter(socket.getOutputStream(), true);
        toServer.println("kaisa hai server bhai");
        BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        System.out.println("server bol raha hai " + fromServer.readLine());
        socket.close();
        toServer.close();
        fromServer.close();
    }
    public static void main(String[] args) {
        Client client = new Client();
        try {
            client.runClient();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
