import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;

public class UdpClient {
    public static void main(String[] args) throws Exception {
        int port = args.length == 0 ? 9091 : Integer.parseInt(args[0]);
        var loopback = InetAddress.getByName("127.0.0.1");
        try (var socket = new DatagramSocket(new InetSocketAddress(loopback, 0))) {
            socket.connect(loopback, port);
            socket.setSoTimeout(1200);
            for (int i = 1; i <= 3; i++) {
                byte[] request = ("update " + i).getBytes(StandardCharsets.UTF_8);
                socket.send(new DatagramPacket(request, request.length));
                byte[] response = new byte[1024];
                var packet = new DatagramPacket(response, response.length);
                try {
                    socket.receive(packet);
                    System.out.println(new String(packet.getData(), packet.getOffset(),
                            packet.getLength(), StandardCharsets.UTF_8));
                } catch (SocketTimeoutException e) {
                    System.out.println("Timed out waiting for update " + i + "; moving on");
                }
            }
        }
    }
}
