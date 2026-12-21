import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class TicketServer {
    public static void main(String[] args) throws IOException {
        try (var server = new ServerSocket()) {
            server.bind(new InetSocketAddress("127.0.0.1", 9090));
            server.setSoTimeout(30_000);
            System.out.println("Listening on " + server.getLocalSocketAddress());
            try (var socket = server.accept();
                 var in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
                 var out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8))) {
                socket.setSoTimeout(5_000);
                System.out.println("Accepted " + socket.getRemoteSocketAddress());
                String request = in.readLine();
                if (request != null) {
                    out.write("ACK: " + request);
                    out.newLine();
                    out.flush();
                }
            }
        }
    }
}
