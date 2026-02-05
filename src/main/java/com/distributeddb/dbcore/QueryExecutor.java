package com.distributeddb.dbcore;

import java.util.*;

public class QueryExecutor {

    public static String execute(String query) {
        query = query.trim().toUpperCase();

        try {
            if (query.startsWith("INSERT")) {
                return handleInsert(query);
            } else if (query.startsWith("SELECT")) {
                return handleSelect(query);
            } else {
                return "Unsupported query";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Query execution failed";
        }
    }

    // INSERT INTO students VALUES (1,Ravi,85)
    private static String handleInsert(String query) throws Exception {
        String valuesPart = query.substring(query.indexOf("(") + 1, query.indexOf(")"));
        String[] values = valuesPart.split(",");

        MetadataManager.TableSchema schema =
            MetadataManager.getTableSchema("students");

        StorageEngine.insertRow(
            schema.getFilePath(),
            Arrays.asList(values)
        );

        return "Insert successful";
    }

    // SELECT * FROM students
    private static String handleSelect(String query) throws Exception {
        MetadataManager.TableSchema schema =
            MetadataManager.getTableSchema("students");

        List<String[]> rows =
            StorageEngine.readAllRows(schema.getFilePath());

        StringBuilder result = new StringBuilder();
        for (String[] row : rows) {
            result.append(Arrays.toString(row)).append("\n");
        }

        return result.length() == 0 ? "No records found" : result.toString();
    }
}
