package com.distributeddb.coordinator;

import java.net.ServerSocket;
import java.net.Socket;

public class CoordinatorServer {

    public static void main(String[] args) {
        int port = 8090;

        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Coordinator started on port " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected");

                new ClientHandler(clientSocket).start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
