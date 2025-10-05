package MultiThreader;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server {
    public Consumer<Socket> getConsumer() {
        return (clientSocket) -> {
            try (PrintWriter toSocket = new PrintWriter(clientSocket.getOutputStream(), true)) {
                toSocket.println("Hello from server " + clientSocket.getInetAddress());
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        };
    };
    
    public static void main(String[] args) throws IOException {
        int port = 8080;
        Server server = new Server();
        try {
            ServerSocket serversocket = new ServerSocket(port);
            serversocket.setSoTimeout(10000);
            while (true) {
                Socket connectAccepted = serversocket.accept();
                System.out.println("connection is accepted address " + connectAccepted.getRemoteSocketAddress());
                Thread thread = new Thread(() -> server.getConsumer().accept(connectAccepted));
                thread.start();

            }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    }
}
