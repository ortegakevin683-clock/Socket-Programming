

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class SenderUpperCase {

    private static final String DEST_IP = "127.0.0.1";
    private static final int DEST_PORT = 2007;

    public static void main(String[] args) throws IOException {
        // Crea il socket UDP su una porta libera qualsiasi
        DatagramSocket socket = new DatagramSocket();
        InetAddress destIpAddr = InetAddress.getByName(DEST_IP);
        
	while (true) {
	System.out.print("Scrivi messaggio ('esci' per terminare) : ");
	String messagge = tastiera.nextLine();

	if (messagge.equalsIgnoreCase("esci")){
	break;
	}




        // Scanner per leggere l'input da tastiera
        Scanner tastiera = new Scanner(System.in);

        System.out.println("Sender avviato. Scrivi 'esci' per chiudere:");

        while (true) {
            System.out.print("Tu: ");
            String message = tastiera.nextLine();

            // Condizione di uscita
            if (message.equalsIgnoreCase("esci")) {
                break;
            }

            // 1. Prepara e invia il pacchetto al Receiver
            byte[] sendBuffer = message.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, destIpAddr, DEST_PORT);
            socket.send(sendPacket);
            System.out.println("Sender: inviato -> " + message);

            // 2. Aspetta la risposta in MAIUSCOLO dal Receiver
            byte[] receiveBuffer = new byte[1024];
            DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
            socket.receive(receivePacket);

            String risposta = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Receiver risponde: " + risposta);
        }
}

        // Chiude risorse e socket
        tastiera.close();
        socket.close();
    }
}
