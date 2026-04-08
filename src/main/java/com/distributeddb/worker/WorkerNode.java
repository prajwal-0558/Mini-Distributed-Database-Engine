package com.distributeddb.worker;

import com.distributeddb.dbcore.DBConnection;
import com.distributeddb.dbcore.QueryExecutor;

import java.io.*;
import java.net.*;
import java.sql.Connection;
import java.sql.Statement;

public class WorkerNode {

    public static void main(String[] args) {

        int port = Integer.parseInt(args[0]);
String dbPath = "data/worker" + args[1] + ".db";

        try {
            Connection conn = DBConnection.getConnection(dbPath);
            Statement st = conn.createStatement();

            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS students (" +
                "id INTEGER PRIMARY KEY, " +
                "name TEXT, " +
                "marks INTEGER)"
            );

            System.out.println("Worker DB initialized");

            ServerSocket server = new ServerSocket(port);
            System.out.println("Worker running on port " + port);

            while (true) {
                Socket socket = server.accept();
                System.out.println("Worker connected");

                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true);

                String query = in.readLine();
                System.out.println("Query: " + query);

                String result = QueryExecutor.execute(query, dbPath);


                out.println(result);

                socket.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}