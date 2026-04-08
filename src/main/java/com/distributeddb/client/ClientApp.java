package com.distributeddb.client;

import java.io.*;
import java.net.*;

public class ClientApp {

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 8090);

            BufferedReader console = new BufferedReader(
                    new InputStreamReader(System.in));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            
            System.out.print("Enter query: ");
            String query = console.readLine();

       
            out.println(query);

       
            String response = in.readLine();
            System.out.println("Result: " + response);

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}