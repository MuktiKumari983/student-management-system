import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;

public class UDPClient {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket=new DatagramSocket();
        String message="Hello UPD Server!";
        byte[] data=message.getBytes();
        InetAddress address= InetAddress.getByName("localhost");
        DatagramPacket packet=new DatagramPacket(data, data.length,address,5001);
        socket.send(packet);
        System.out.println("Message sent");
        socket.close();
    }
}
