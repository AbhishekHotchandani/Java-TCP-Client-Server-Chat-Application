import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {

    private ServerSocket serverSocket;
    private Socket socket;

    private PrintWriter writer;
    private BufferedReader reader;
    private Scanner scanner;

    public Server() throws IOException {

        // Don't create a local variable here.
        // Initialize the instance variable.
        serverSocket = new ServerSocket(6000);

    }

    public void start() throws IOException {

        System.out.println("Server Started...");
        System.out.println("Waiting for Client...");

        socket = serverSocket.accept();

        System.out.println("Client Connected Successfully!");

        writer = new PrintWriter(socket.getOutputStream(), true);

        reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        scanner = new Scanner(System.in);

        SenderThread senderThread = new SenderThread(writer, scanner);
        ReceiverThread receiverThread = new ReceiverThread(reader, "CLIENT");

        senderThread.start();
        receiverThread.start();

    }

    public static void main(String[] args) throws IOException {

        Server server = new Server();
        server.start();

    }
}