package ServerService;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;


import Data.User;
public class Server {
	private static final int PORT = 1234; 
	private static Set<User> clients = Collections.synchronizedSet(new HashSet<>());
	private static ServerSocket serverSocket=null;
	public static void main(String[] args) { 
	     try { 
	         serverSocket = new ServerSocket(PORT); 
	         System.out.println("Server is running and waiting for connections.."); 
	         // Accept incoming connections 
	         while (true) { 
	             Socket clientSocket = serverSocket.accept(); 
	             //System.out.println("New client connected: " + clientSocket); 
	             // Create a new client handler for the connected client 
	             ClientHandler clientHandler = new ClientHandler(clientSocket,clients);
	             new Thread(clientHandler).start(); 
	         } 
	     } catch (IOException e) { 
	         e.printStackTrace(); 
	     }
	     catch(Exception e) {
	    	e.printStackTrace(); 
	     }
	     finally {
	    	 if(serverSocket!=null) {
	    		 try {
					serverSocket.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	    	 }
	     }
	 }  
}
