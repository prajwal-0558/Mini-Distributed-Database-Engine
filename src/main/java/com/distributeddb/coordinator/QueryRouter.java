package com.distributeddb.coordinator;

import java.io.PrintWriter;
import java.net.Socket;

public class QueryRouter {

    public static void sendToWorker(String query, int workerPort) {
        try {
            System.out.println("[Coordinator] Sending query to worker on port " + workerPort);

            Socket socket = new Socket("localhost", workerPort);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            out.println(query);

            socket.close();

            System.out.println("[Coordinator] Query sent to worker");

        } catch (Exception e) {
            System.out.println("[Coordinator] ERROR sending to worker");
            e.printStackTrace();
        }
    }
}
