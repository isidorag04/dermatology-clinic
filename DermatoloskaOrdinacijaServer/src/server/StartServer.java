package server;

import form.FrmServer;

public class StartServer {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            new FrmServer().setVisible(true);
        });

    }
}