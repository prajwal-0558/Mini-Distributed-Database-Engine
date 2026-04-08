package com.distributeddb.coordinator;

import java.net.*;

public class CoordinatorServer {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(8090);
        System.out.println("Coordinator running on 8090");

        while (true) {
            Socket client = server.accept();
            new ClientHandler(client).start();
        }
    }
}