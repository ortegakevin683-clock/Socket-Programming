import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ReceiverUpperCase{

    private static final int LISTEN_PORT = 2007;

    public static void main(String[] args) throws IOException {
        // Crea il socket sulla porta in ascolto
       DatagramSocket socket = new DatagramSocket(LISTEN_PORT);
        byte[] receiveBuffer = new byte[1024];

        System.out.println("Receiver: in ascolto sulla porta " + LISTEN_PORT + "...");

        while (true) {
            // Prepara il pacchetto per ricevere i dati
            DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
           socket.receive(receivePacket); // Si blocca finche non arriva un messaggio

            // Estrae il messaggio ricevuto
            String message = new String(receivePacket.getData(), 0, receivePacket.getLength());
            
            // Trasforma il messaggio in maiuscolo
           String upperMessage = message.toUpperCase();
           System.out.println("Receiver: ricevuto '" + message + "' trasformato in: " + upperMessage);
        }
    }
}
