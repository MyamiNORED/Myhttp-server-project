package com.yourname;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.InetAddress;


public class App 
{
    public static void main( String[] args )
    {

	System.out.println("Starting HTTP server on port 4221 ...");

	try{
		//Create a server socket that listens on port 4221.
		//PORT explanation :
		//Ports range from 0 to 65535 .Well known use port 0-1023.
		//HTTP typically uses port 80,HTTPS uses 443.we're using 
		//4221 as a developement port that doesn't require 
		//adminisrtive previliges
		//

		ServerSocket serverSocket = new ServerSocket(4221);

		//set SO_REUSEADDR to true ,which allows the socket to be bound even 
		//if previous connections are in a timeout state. This is useful for
		//developement when you restart your server frequently;
		
		

		serverSocket.setReuseAddress(true);


		//Get the server ip and display it 
		InetAddress serverIP = InetAddress.getLocalHost();
		System.out.println("Server started at: "+ serverIP.getHostAddress() +":4221");
		System.out.println("Waiting for client Conections ...");


		
		while(true){
		
		//accpet returns a Socket object representing the connection to the client
		//this is a different socket from the ServerSocket - it's dedicated to
		//communication with a specific client
		//



		Socket clientSocket = serverSocket.accept();

		//Display connection information


		System.out.println("Client connected from: "+
				clientSocket.getInetAddress().getHostAddress()+
				":"+clientSocket.getPort());




		clientSocket.close();
		System.out.println("Connection closed with client : "+
				clientSocket.getInetAddress().getHostAddress());
		System.out.println("End of Demonstration");
		}
	}catch (IOException e){
		System.out.println("Network error : "+e.getMessage());

		e.printStackTrace();

	}


    }
}
