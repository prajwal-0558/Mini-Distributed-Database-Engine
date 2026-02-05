import com.distributeddb.dbcore.QueryExecutor;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class WorkerNode {

    public static void main(String[] args) {
        int port = 8091;

        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Worker running on port " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Worker accepted connection");

                BufferedReader in =
                    new BufferedReader(new InputStreamReader(socket.getInputStream()));

                String query = in.readLine();
                System.out.println("Worker received query: " + query);

                String result = QueryExecutor.execute(query);
                System.out.println("Execution result:\n" + result);


                socket.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
