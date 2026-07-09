import java.io.BufferedReader;
import java.io.IOException;

public class ReceiverThread extends Thread {

    private BufferedReader reader;
    private String senderName;

    public ReceiverThread(BufferedReader reader, String senderName) {
        this.reader = reader;
        this.senderName = senderName;
    }

    @Override
    public void run() {

        try {

            String message;

            while ((message = reader.readLine()) != null) {

                System.out.println("[" + senderName + "] : " + message);

            }

        } catch (IOException e) {

            System.out.println(senderName + " disconnected.");

        }
    }
}