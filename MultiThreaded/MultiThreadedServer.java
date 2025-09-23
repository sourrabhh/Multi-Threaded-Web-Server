import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class MultiThreadedServer {

    public Consumer<Socket> getConsumer()
    {
        return(clientSocket) -> {
            try {
                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream());
                toClient.println("Hello From Server");
                toClient.close();
                clientSocket.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }

    public static void main(String[] args) {
        int port = 8020;
        MultiThreadedServer server = new MultiThreadedServer();

        try {
            ServerSocket socket =new ServerSocket(port);
            socket.setSoTimeout(10000);
            System.out.println("Server is Listening on Port "+port);

            while (true) {
                Socket acceptedSocket = socket.accept();
                Thread thread = new Thread(() -> server.getConsumer().accept(acceptedSocket));
                thread.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
