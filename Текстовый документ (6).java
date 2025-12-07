import java.io.*;
import java.util.*;

public class LoginSystem {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("(1) register  (2) login: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n == 1) {
            System.out.print("Username: ");
            String u = sc.nextLine();
            System.out.print("Password: ");
            String p = sc.nextLine();

            FileWriter fw = new FileWriter("users.txt", true);
            fw.write(u + ":" + p + "\n");
            fw.close();

            System.out.println("Registered!");
        } else {
            System.out.print("Username: ");
            String u = sc.nextLine();
            System.out.print("Password: ");
            String p = sc.nextLine();

            List<String> lines = java.nio.file.Files.readAllLines(java.nio.file.Path.of("users.txt"));

            boolean ok = lines.contains(u + ":" + p);
            System.out.println(ok ? "Login successful!" : "Wrong credentials!");
        }
    }
}
