import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class SingleThreadedServer
{
    public void run() throws IOException
    {
        int port = 8020;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(10000);
        while (true) {
            try {
                    System.out.println("Server is listening on Port " +port);
                    Socket acceptedConnection = socket.accept();
                    System.out.println("Connection Accepted from client "+acceptedConnection.getRemoteSocketAddress());
                    PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream());
                    BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));

                    toClient.println("Hello From the Server");
                    toClient.close();
                    fromClient.close();
                    acceptedConnection.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

        }
    }
    public static void main(String[] args) {
        SingleThreadedServer server = new SingleThreadedServer();
        try {
            server.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}