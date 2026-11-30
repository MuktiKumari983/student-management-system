import java.util.Scanner;

public class StudentLogin {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String storedEmail="student@gmail.com";
        String storedPassword="java@123";
        System.out.println("Enter email: ");
        String email=sc.nextLine();
        System.out.println("Enter password: ");
        String password= sc.nextLine();
        if(email.equals(storedEmail)&&password.equals(storedPassword)){
            System.out.println("Login successful");
        }
        else {
            System.out.println("Invalid credentials");
        }
    }
}
