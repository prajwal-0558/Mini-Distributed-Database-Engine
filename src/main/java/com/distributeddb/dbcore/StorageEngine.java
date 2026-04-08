package com.distributeddb.dbcore;

import java.sql.*;

public class StorageEngine {

    public static String executeQuery(String query, String dbPath) {
        try {
            Connection conn = DBConnection.getConnection(dbPath);
            Statement st = conn.createStatement();

            if (query.toUpperCase().startsWith("INSERT")) {

    int id = Integer.parseInt(
        query.split("\\(")[1].split(",")[0].trim()
    );

    ResultSet rs = st.executeQuery("SELECT * FROM students WHERE id=" + id);

    if (rs.next()) {
        return "Error: ID already exists";
    }

    st.executeUpdate(query);
    return "Insert successful";
}

            if (query.toUpperCase().startsWith("SELECT")) {
                ResultSet rs = st.executeQuery(query);

                StringBuilder result = new StringBuilder();
                while (rs.next()) {
                    result.append(
                        rs.getInt("id") + "," +
                        rs.getString("name") + "," +
                        rs.getInt("marks")
                    ).append(" | ");
                }

                return result.length() == 0 ? "No data" : result.toString();
            }

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }

        return "Invalid query";
    }
}