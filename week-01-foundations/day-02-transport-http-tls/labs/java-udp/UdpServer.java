import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

public class UdpServer {
    public static void main(String[] args) throws Exception {
        int port = args.length == 0 ? 9091 : Integer.parseInt(args[0]);
        try (var socket = new DatagramSocket(port, InetAddress.getByName("127.0.0.1"))) {
            socket.setSoTimeout(15000);
            System.out.println("UDP listening on " + socket.getLocalSocketAddress());
            for (int i = 0; i < 3; i++) {
                byte[] buffer = new byte[1024];
                var packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);
                String message = new String(packet.getData(), packet.getOffset(),
                        packet.getLength(), StandardCharsets.UTF_8);
                System.out.println("Received from " + packet.getSocketAddress() + ": " + message);
                if ("update 2".equals(message)) {
                    System.out.println("Simulating missing reply");
                    continue;
                }
                byte[] reply = ("ACK: " + message).getBytes(StandardCharsets.UTF_8);
                socket.send(new DatagramPacket(reply, reply.length, packet.getSocketAddress()));
            }
        }
    }
}
