import java.io.ObjectOutputStream;
import java.net.Socket;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class p4 extends UnicastRemoteObject implements P4Interface {

    protected p4() throws RemoteException {
        super();
    }

    @Override
    public void processS2(int s2) throws RemoteException {
        System.out.println("s2 recu de p3 (RMI) : " + s2);
        

        int s3 = s2 * 4;
        System.out.println("s3 calcule (s2 * 4) : " + s3);

    
        try {
            System.out.println("Envoi de s3 a p1 via TCP port 4000...");
            Socket socketP1 = new Socket("localhost", 4000);
            ObjectOutputStream dos = new ObjectOutputStream(socketP1.getOutputStream());
            dos.writeInt(s3);
            dos.flush();
            socketP1.close();
            System.out.println("s3 a ete bien envoye a p1.");
        } catch (Exception e) {
            System.err.println("Erreur: P1 n'est peut-etre pas en ecoute. " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
    
            try {
                LocateRegistry.createRegistry(1099);
                System.out.println("RMI registry cree sur le port 1099.");
            } catch (Exception e) {
                System.out.println("RMI registry existe deja sur le port 1099.");
            }

            p4 obj = new p4();
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            registry.rebind("P4Service", obj);

            System.out.println("Serveur p4 demarre et service 'P4Service' enregistre dans rmiregistry.");
            System.out.println("En attente d'appels RMI depuis p3...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
