package server;

import java.net.ServerSocket;
import java.net.Socket;
import thread.ClientHandler;

public class Server extends Thread {

    private ServerSocket serverSocket;

    @Override
    public void run() {

        try {

            serverSocket = new ServerSocket(9000);

            System.out.println("Server je pokrenut.");

            while (!serverSocket.isClosed()) {

                Socket socket = serverSocket.accept();

                System.out.println("Klijent se povezao.");

                ClientHandler clientHandler
                        = new ClientHandler(socket);

                clientHandler.start();
            }

        } catch (Exception ex) {

            if (serverSocket == null || !serverSocket.isClosed()) {
                ex.printStackTrace();
            }
        }
    }

    public void stopServer() {

        try {

            if (serverSocket != null && !serverSocket.isClosed()) {

                serverSocket.close();

                System.out.println("Server je zaustavljen.");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
