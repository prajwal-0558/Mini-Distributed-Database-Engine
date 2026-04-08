package com.distributeddb.dbcore;

public class QueryExecutor {

    public static String execute(String query, String dbPath) {

        if (query == null || query.trim().isEmpty()) {
            return "Empty query";
        }
        return StorageEngine.executeQuery(query, dbPath);
    }
}