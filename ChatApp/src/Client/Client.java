package Client;
import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    private static Scanner scanner = new Scanner(System.in);
    private static BufferedWriter bufferedWriter = null;
    private static BufferedReader bufferedReader = null;
    private static Socket socket = null;

    public static void main(String[] args) {
        try {
            socket = new Socket("localhost", 1234);

            bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

            // Thread to send messages to the server
            Thread sendThread = new Thread(Client::sendMessage);

            // Thread to receive messages from the server
            Thread receiveThread = new Thread(Client::receiveMessage);

            sendThread.start();
            receiveThread.start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void sendMessage() {
        try {
            while (true) {
                String msgToSend = scanner.nextLine();
                bufferedWriter.write(msgToSend);
                bufferedWriter.newLine();
                bufferedWriter.flush();

                if (msgToSend.equalsIgnoreCase("BYE")) {
                    socket.close(); // close socket immediately
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Connection closed.");
        }
    }

    public static void receiveMessage() {
        try {
            String msgFromServer;
            while ((msgFromServer = bufferedReader.readLine()) != null) {
                System.out.println(msgFromServer); // no "Server:" prefix
            }
        } catch (IOException e) {
            System.out.println("Disconnected from server.");
        }
    }
}
