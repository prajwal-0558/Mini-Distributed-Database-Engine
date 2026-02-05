package com.distributeddb.coordinator;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler extends Thread {

    private Socket clientSocket;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader in =
                new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out =
                new PrintWriter(clientSocket.getOutputStream(), true);

            String query = in.readLine();
            System.out.println("[Coordinator] Query received: " + query);

            QueryRouter.sendToWorker(query, 8091);

            out.println("Query forwarded to worker successfully");

            clientSocket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
