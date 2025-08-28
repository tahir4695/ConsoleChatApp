package Data;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;

public class User {
	
	private Socket clientSocket; 

	private PrintWriter write; 
    private BufferedReader read;
    
    private String Username;
    
    private InputStream inStream;
    private OutputStream outStream;
    
    public User(String Username,Socket clientSocket) {
    	this.Username=Username;
    	try {
	    	this.clientSocket=clientSocket;
	    	this.inStream = clientSocket.getInputStream(); 
	    	this.outStream = clientSocket.getOutputStream();
	    	
	    	this.read=new BufferedReader(new InputStreamReader(inStream));
	    	this.write=new PrintWriter(outStream, true);
    	}
    	catch(Exception ex) {
    		System.out.println(ex.getMessage());
    	}
    	
    }

	public PrintWriter getWrite() {
		return write;
	}

	public BufferedReader getRead() {
		return read;
	}

	public String getUsername() {
		return Username;
	}
	public Socket getClientSocket() {
		return clientSocket;
	}
}
