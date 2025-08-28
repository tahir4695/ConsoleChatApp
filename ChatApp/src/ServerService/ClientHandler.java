package ServerService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Set;
import Data.User;

class ClientHandler implements Runnable {
    private User user;           // The client this handler is responsible for
    private Set<User> clients;   // All connected clients
    private Socket socket;

    public ClientHandler(Socket socket, Set<User> clients) {
        this.socket = socket;
        this.clients = clients;
    }

    @Override
    public void run() {
        try (
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)
        ) {
            // Ask for username
            writer.println("Enter your username: ");
            String username = reader.readLine();

            this.user = new User(username, socket);
            clients.add(user);

            // Broadcast join message (system message)
            String joinMsg = username + " joined the chat";
            System.out.println(joinMsg);
            broadcast(joinMsg, true);

            // Continuously listen for messages
            String message;
            while ((message = reader.readLine()) != null) {
                System.out.println(user.getUsername() + ": " + message);
                broadcast(message, false);
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // Remove client on disconnect
            clients.remove(user);
            String leftMsg = user.getUsername() + " left the chat";
            System.out.println(leftMsg);
            broadcast(leftMsg, true);
        }
    }

    // Broadcast message to all clients
    private void broadcast(String message, boolean systemMessage) {
        synchronized (clients) {
            for (User u : clients) {
                if (u != user && u.getClientSocket().isConnected()) {
                    if (systemMessage) {
                        u.getWrite().println(message); // system msg (no username prefix)
                    } else {
                        u.getWrite().println(user.getUsername() + ": " + message);
                    }
                }
            }
        }
    }
}
