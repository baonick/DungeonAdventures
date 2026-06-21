
package DungeonAdventures;

import java.io.*;
import java.net.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {

    public static void main(String[] args) throws IOException{

        ServerSocket sw = new ServerSocket(2000);

        System.out.println("server avviato");

        ExecutorService ex= Executors.newFixedThreadPool(10);

        while(true){
            
            Socket s = sw.accept();

            ex.execute(new Task(s));

            System.out.println("risposto al client");
            
        }

       


    }
}
