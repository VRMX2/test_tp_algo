import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class p3 {
    public static void main(String[] args) {
        try {
            DatagramSocket udpSocket = new DatagramSocket(3000);
            System.out.println("p3 demarre et en attente de donnees depuis p2 sur le port UDP 3000...");

            byte[] buffer = new byte[1024];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            udpSocket.receive(packet);
            
            String msg = new String(packet.getData(), 0, packet.getLength());
            String[] parts = msg.trim().split(",");
            int n = Integer.parseInt(parts[0]);
            int s1 = Integer.parseInt(parts[1]);
            
            System.out.println("N et s1 recus depuis p2 (UDP) : N=" + n + ", s1=" + s1);
            udpSocket.close();

            // Calculer s2
            int s2 = (s1 * 3) + n;
            System.out.println("s2 calcule ((s1 * 3) + N) : " + s2);

            // Connecter a p4 via RMI et envoyer s2
            System.out.println("Connexion a p4 via RMI (port 1099) pour envoyer s2...");
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            P4Interface stub = (P4Interface) registry.lookup("P4Service");
            
            stub.processS2(s2);
            System.out.println("s2 envoye a p4 avec succes.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
