import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args){
        try(ServerSocket serverSocket=new ServerSocket(5000)){
            System.out.println("Server started on port 5000...");
            while(true) {
                System.out.println("Waiting for client...");
                try (Socket socket = serverSocket.accept()) {
                    System.out.println("Client connected...");
                    BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
                    output.println("Welcome to the Java Server! Type 'exit' to disconnect.");
                    String message;
                    while ((message=input.readLine())!=null) {
                        if(message.equalsIgnoreCase("exit")){
                            System.out.println("Client requested disconnect.");
                            output.println("Goodbye! Disconnecting...");
                            break;
                        }
                        System.out.println("Client says " + message);
                        output.println("Server (UPPERCASE):"+message.toUpperCase());
                    }
                }
            }
        }
        catch (IOException e){
            System.out.println("Client connection error: " + e.getMessage());;
        }
    }
}
