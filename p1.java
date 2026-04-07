import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class p1 {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Entrez un entier N : ");
            int n = scanner.nextInt();
            scanner.close();

            ServerSocket serverSocket = new ServerSocket(4000);
            System.out.println("p1 en ecoute sur le port 4000 (TCP) pour recevoir s3...");

            // 1. Envoyer N a p2 via TCP
            try {
                System.out.println("Envoi de N a p2 via TCP...");
                Socket socketP2 = new Socket("localhost", 2000);
                ObjectOutputStream dosP2 = new ObjectOutputStream(socketP2.getOutputStream());
                dosP2.writeInt(n);
                dosP2.flush();
                socketP2.close();
            } catch (Exception e) {
                System.err.println("Erreur: P2 n'est peut-etre pas encore lance. " + e.getMessage());
            }

            // Attente de p4
            System.out.println("En attente de s3 depuis p4...");
            Socket socketP4 = serverSocket.accept();
            ObjectInputStream disP4 = new ObjectInputStream(socketP4.getInputStream());
            int s3 = disP4.readInt();
            
            System.out.println("===============================");
            System.out.println("Valeur finale s3 (recue de p4) : " + s3);
            System.out.println("===============================");
            
            socketP4.close();
            serverSocket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
