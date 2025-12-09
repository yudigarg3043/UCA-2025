import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/**
 * Simple Echo client that connects to EchoServer, send a message, and prints servers replt.
 */
public class EchoClient {

  /**
   * Entry point of the EchoClient.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    String hostServer = "localhost";
    int serverPort = 12345;

    try (
        Socket socket = new Socket(hostServer, serverPort);
        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        Scanner scn = new Scanner(System.in);
    ) {
      System.out.println("Client connected to the server on port " + serverPort);

      String msg;
      while (true) {
        System.out.println("Enter a line (type 'exit' to quit): ");
        msg = scn.nextLine();

        if ("exit".equals(msg)) {
          break;
        }
        out.println(msg);
        System.out.println("Server Replied: " + in.readLine());
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
