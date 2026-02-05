package com.distributeddb.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientApp {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 8090); // Coordinator port

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in =
                new BufferedReader(new InputStreamReader(socket.getInputStream()));

            out.println("SELECT * FROM students");

            String response = in.readLine();
            System.out.println("Client received: " + response);

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
