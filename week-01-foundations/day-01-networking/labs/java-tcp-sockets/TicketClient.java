import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class TicketClient {
    public static void main(String[] args) throws IOException {
        try (var socket = new Socket()) {
            socket.connect(new InetSocketAddress("127.0.0.1", 9090), 3_000);
            socket.setSoTimeout(5_000);
            try (var in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
                 var out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8))) {
                System.out.println(socket.getLocalSocketAddress() + " -> " + socket.getRemoteSocketAddress());
                out.write("ticket 101");
                out.newLine();
                out.flush();
                System.out.println(in.readLine());
            }
        }
    }
}
