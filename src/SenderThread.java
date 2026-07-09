import java.io.PrintWriter;
import java.util.Scanner;

public class SenderThread extends Thread {

    private PrintWriter writer;
    private Scanner scanner;

    public SenderThread(PrintWriter writer, Scanner scanner) {

        this.writer = writer;
        this.scanner = scanner;

    }

    @Override
    public void run() {

        while (true) {

            String message = scanner.nextLine();

            System.out.println("[YOU] : " + message);

            writer.println(message);

        }

    }
}