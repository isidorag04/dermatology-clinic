/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communication;

import java.io.ObjectOutputStream;
import java.net.Socket;

public class Sender {

    private final Socket socket;

    public Sender(Socket socket) {
        this.socket = socket;
    }

    public void send(Object object) throws Exception {

        ObjectOutputStream outputStream =
                new ObjectOutputStream(
                        socket.getOutputStream()
                );

        outputStream.writeObject(object);
        outputStream.flush();
    }
}
