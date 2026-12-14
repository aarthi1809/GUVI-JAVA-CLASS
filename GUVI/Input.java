import java.io.IOException;
import java.util.Scanner;
public class Input {
    public static void main(String[] args) throws IOException {
        System.out.println("Enter your name: ");
        // char username = (char) System.in.read();
        Scanner sc = new Scanner(System.in);
        String username = sc.nextLine(); // reads the full line of input 
        //String username = sc.next(); // readas single word only
        System.out.println("Hello : " + username);
    } 
}
