import java.util.Scanner;

public class StudentLogin {
    public static void main(String[] args){
        LoginService loginService=new LoginService();
        Scanner sc=new Scanner(System.in);
        int maxAttempts=3;
        boolean loggedIn=false;
        for(int attempt=1;attempt<=maxAttempts;attempt++){
            System.out.println("Enter email: ");
           String email= sc.nextLine();
            System.out.println("Enter password: ");
            String password= sc.nextLine();
            if (loginService.authenticate(email,password)){
                System.out.println("Login Successful");
                loggedIn=true;
                break;
            }
            else{
                int attemptsLeft=maxAttempts-attempt;
                System.out.println("Invalid credentials , Attempts left "+attemptsLeft);
            }
            System.out.println();
        }
        if (!loggedIn){
            System.out.println("Maximum login attempts reached. Access denied.");
        }
        sc.close();
    }
}
