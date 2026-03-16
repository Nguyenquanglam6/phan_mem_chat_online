import java.io.*;
import java.net.*;

public class ClientHandler extends Thread {
    Socket socket;
    PrintWriter out;
    BufferedReader in;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public void sendMessage(String msg) {
        out.println(msg);
    }

    public void run() {
        try {
            in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(
                    socket.getOutputStream(), true);

          
            String name = in.readLine();
            Server.broadcast(name + " đã tham gia!", this);

            String msg;
            while ((msg = in.readLine()) != null) {
                Server.broadcast(name + ": " + msg, this);
            }
        } catch (Exception e) {
            System.out.println("Client rời");
        }
    }
}
    