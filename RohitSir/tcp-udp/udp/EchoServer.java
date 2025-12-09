import java.net.*;

class EchoServer {
  public static void main(String[] args) throws Exception {
    while (true) {
      DatagramSocket d = new DatagramSocket(9090);
      byte[] received = new byte[1024];
      DatagramPacket dp = new DatagramPacket(received, received.length); //Constructs a Datagram Packet for receiving packets of length length
      d.receive(dp);
      InetAddress ipAddress = dp.getAddress();
      String message = new String(dp.getData());
      System.out.println(ipAddress + " " + message);
    }
  }
}
