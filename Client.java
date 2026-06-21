package DungeonAdventures;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    

    public static void main(String[] args) throws IOException{

        InetAddress ip=InetAddress.getByName("localhost");
        Socket s= new Socket(ip,2000);

        DataInputStream input = new DataInputStream(s.getInputStream());
        DataOutputStream output = new DataOutputStream(s.getOutputStream());

        Scanner scanner = new Scanner(System.in);

        String sInput = input.readUTF();

        System.out.println(sInput);

        String sOutput;

        while(true){
            sInput=input.readUTF();

            if(sInput.equals("terminato"))break;

            System.out.println(sInput);
            System.out.println("Inserire comando");
            sOutput= scanner.nextLine();
            output.writeUTF(sOutput);

            sInput=input.readUTF();
            System.out.println(sInput);

        }

        System.out.println("partita finita");
        s.close();
        scanner.close();
    }

}
