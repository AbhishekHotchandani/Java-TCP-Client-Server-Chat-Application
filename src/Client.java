import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    private Socket socket;

    private PrintWriter writer;
    private BufferedReader reader;
    private Scanner scanner;

    public Client() throws IOException {

        socket = new Socket("localhost", 6000);

    }

    public void start() throws IOException {

        writer = new PrintWriter(socket.getOutputStream(), true);

        reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        scanner = new Scanner(System.in);

        SenderThread senderThread = new SenderThread(writer, scanner);
        ReceiverThread receiverThread = new ReceiverThread(reader, "SERVER");

        senderThread.start();
        receiverThread.start();

    }

    public static void main(String[] args) throws IOException {

        Client client = new Client();
        client.start();

    }
}