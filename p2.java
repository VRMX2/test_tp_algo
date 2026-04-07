import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class p2 {
    public static void main(String[] args) {
        try {
            System.out.println("p2 demarre et en attente de N depuis p1 (TCP port 2000)...");
            ServerSocket serverSocket = new ServerSocket(2000);
            
            Socket socketP1 = serverSocket.accept();
            ObjectInputStream dis = new ObjectInputStream(socketP1.getInputStream());
            int n = dis.readInt();
            System.out.println("N recu de p1 : " + n);
            
            socketP1.close();
            serverSocket.close();
            
            // Calculer s1
            int s1 = n * 2;
            System.out.println("s1 calcule (N * 2) : " + s1);

            // Envoyer N et s1 a p3 via UDP
            System.out.println("Envoi de N et s1 a p3 via UDP...");
            DatagramSocket udpSocket = new DatagramSocket();
            String msg = n + "," + s1;
            byte[] buffer = msg.getBytes();
            InetAddress address = InetAddress.getByName("localhost");
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, 3000);
            udpSocket.send(packet);
            udpSocket.close();
            
            System.out.println("Fin de l'execution de p2.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
