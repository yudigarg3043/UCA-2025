import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Simple Echo Server that listens  on a port and echoes messages back to connected client.
 */
public class EchoServer {
  /**
   * Entry point of the EchoServer.
   *
   * @param args command-line argument
   */
  public static void main(String[] args) {
    int port = 12345;
    ServerSocket server;

    try {
      server = new ServerSocket(port);
      System.out.println("Server Started on port " + port);
    } catch (Exception e) {
      System.out.println("Failed to strat server on port " + port);
      return;
    }

    while (true) {
      try {
        Socket client = server.accept();
        System.out.println("Client connected: " + client.getRemoteSocketAddress());

        Thread t = new Thread(() -> handleClient(client));
        t.start();
      } catch (Exception e) {
        System.out.println("Error Accepting connection.");
      }
    }
  }

  /** Handles communication with a single client. */
  public static void handleClient(Socket client) {
    try (
        BufferedReader in = new BufferedReader(
            new InputStreamReader(client.getInputStream()));
        PrintWriter out = new PrintWriter(client.getOutputStream(), true)
    ) {
      String line;
      while ((line = in.readLine()) != null) {
        System.out.println("Received from client " + line);
        out.println("Echo: " + line);
      }
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      closeConnection(client);
    }
  }

  /** Closes the client Connection Safely. */
  public static void closeConnection(Socket client) {
    try {
      client.close();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
