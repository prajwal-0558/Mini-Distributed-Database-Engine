package com.distributeddb.coordinator;

import java.io.*;
import java.net.*;

public class QueryRouter {

    static int[] ports = {8091, 8092};

    public static String route(String query) {

        try {


if (query.toUpperCase().startsWith("SELECT") && query.toUpperCase().contains("WHERE")) {

    int id = Integer.parseInt(
        query.split("id")[1].split("=")[1].trim()
    );

    int primary = ports[id % ports.length];
    int replica = ports[(id + 1) % ports.length];

    
    try {
        Socket s = new Socket("localhost", primary);

        PrintWriter out = new PrintWriter(
                s.getOutputStream(), true);

        BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));

        out.println(query);

        String res = in.readLine();
                        System.out.println("From worker " + primary + ": " + res);

        return res;

    } catch (Exception e) {
        System.out.println("Primary failed, using replica");

        try {
            Socket s = new Socket("localhost", replica);

            PrintWriter out = new PrintWriter(
                    s.getOutputStream(), true);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));

            out.println(query);

            String res = in.readLine();
            s.close();

            return res;

        } catch (Exception ex) {
            return "Both workers failed";
        }
    }
}
            if (query.toUpperCase().startsWith("SELECT")) {

                StringBuilder finalResult = new StringBuilder();

                for (int port : ports) {
                    try {
                        Socket s = new Socket("localhost", port);

                        PrintWriter out = new PrintWriter(
                                s.getOutputStream(), true);

                        BufferedReader in = new BufferedReader(
                                new InputStreamReader(s.getInputStream()));

                        out.println(query);

                        String res = in.readLine();
                        System.out.println("From worker " + port + ": " + res);

                        if (res != null && !res.trim().isEmpty() && !res.equals("No data")) {
                            finalResult.append(res).append(" | ");
                        }

                        s.close();

                    } catch (Exception e) {
                        System.out.println("Worker " + port + " not available");
                    }
                }

                if (finalResult.length() == 0) return "No data";


String[] rows = finalResult.toString().split("\\|");


java.util.Set<String> unique = new java.util.LinkedHashSet<>();
for (String row : rows) {
    if (!row.trim().isEmpty()) {
        unique.add(row.trim());
    }
}


StringBuilder finalOutput = new StringBuilder();
for (String row : unique) {
    finalOutput.append(row).append(" | ");
}

return finalOutput.toString();
            }

if (query.toUpperCase().startsWith("INSERT")) {

    int id = Integer.parseInt(
        query.split("\\(")[1].split(",")[0].trim()
    );

    for (int port : ports) {
        try {
            Socket s = new Socket("localhost", port);

            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));

            
            out.println("SELECT * FROM students WHERE id=" + id);

            String res = in.readLine();
            s.close();

            if (res != null && !res.equals("No data")) {
                return "Error: ID already exists";
            }

        } catch (Exception e) {
            
        }
    }
}
            
            int workerPort = ports[0];

            if (query.toUpperCase().startsWith("INSERT")) {

    int id = Integer.parseInt(
            query.split("\\(")[1].split(",")[0].trim()
    );

    int primary = ports[id % ports.length];
    int replica = ports[(id + 1) % ports.length];

  
    for (int port : new int[]{primary, replica}) {

        try {
            Socket s = new Socket("localhost", port);

            PrintWriter out = new PrintWriter(
                    s.getOutputStream(), true);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));

            out.println(query);
            in.readLine(); 

            s.close();

        } catch (Exception e) {
            System.out.println("Worker " + port + " failed during replication");
        }
    }

    return "Insert replicated";
}

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "Error routing query";
    }
}