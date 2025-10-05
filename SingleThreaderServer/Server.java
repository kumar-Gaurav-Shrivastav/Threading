package SingleThreaderServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;


public class Server {
    public void RunServer() throws IOException, UnknownHostException {
        int port = 8080;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(10000);
        while(true) {
            System.out.println("server is listening on port " + port);
            Socket connectAccepted = socket.accept();
            System.out.println("connection is accepted " + connectAccepted.getRemoteSocketAddress());
            PrintWriter toclient = new PrintWriter(connectAccepted.getOutputStream(), true);
            toclient.println("kaisa bai client bhai");
            BufferedReader fromClient = new BufferedReader(new InputStreamReader(connectAccepted.getInputStream()));
            System.out.println("client ne bola " + fromClient.readLine());
        }
    }
    public static void main(String[] args) {
        Server server = new Server();
        try {
            server.RunServer();
        } catch (Exception ex) {
            // TODO: handle exception
            ex.printStackTrace();
        }        
    }
}
