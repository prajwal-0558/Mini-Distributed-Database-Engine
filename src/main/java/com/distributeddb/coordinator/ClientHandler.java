package com.distributeddb.coordinator;

import java.io.*;
import java.net.*;

public class ClientHandler extends Thread {

    private Socket client;

    public ClientHandler(Socket s) {
        this.client = s;
    }

    public void run() {
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(client.getInputStream()));

            PrintWriter out = new PrintWriter(
                    client.getOutputStream(), true);

            String query = in.readLine();
            System.out.println("Received: " + query);

            String result = QueryRouter.route(query);

            out.println(result);
            client.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}