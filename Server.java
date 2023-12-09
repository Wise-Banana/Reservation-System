import javax.swing.*;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;

public class Server {

    @SuppressWarnings("InfiniteLoopStatement")
    public static void main(String[] args) {
        ServerSocket server = null;

        try {
            server = new ServerSocket(4242);
            server.setReuseAddress(true);
            while (true) {
                Socket client = server.accept();
                Menu multiClient = new Menu(client);
                new Thread(multiClient).start();
                System.out.println("and Counting");
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            System.out.println("Out of loop");

            if (server != null) {
                System.out.println("Null server");

                try {
                    server.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}


