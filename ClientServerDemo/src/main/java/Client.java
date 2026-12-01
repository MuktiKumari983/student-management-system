import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args){
        try(Socket socket=new Socket("localhost",5000);
            Scanner sc=new Scanner(System.in)){
            System.out.println("Connected to server!");
            BufferedReader input=new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output=new PrintWriter(socket.getOutputStream(),true);
            System.out.println("Server: " + input.readLine());
            while(true) {
                System.out.print("Enter message (or 'exit' to quit): ");
                String userMessage=sc.nextLine();
                output.println(userMessage);
                String response = input.readLine();
                System.out.println("Server response " + response);
                if(userMessage.equalsIgnoreCase("exit")){
                    break;
                }
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
