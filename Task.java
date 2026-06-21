package DungeonAdventures;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Random;

public class Task implements Runnable {
    private Socket s;

    public Task(Socket s) {
        this.s = s;
    }

    @Override
    public void run() {

        try {

            DataInputStream input = new DataInputStream(s.getInputStream());
            DataOutputStream output = new DataOutputStream(s.getOutputStream());

            Random rnd = new Random();
            
            int plGiocatore = rnd.nextInt(100)+1;
            int numPozioni = rnd.nextInt(5);

            int plMostro = rnd.nextInt(100)+1;

            output.writeUTF("inizio della partita\npunti vita del giocatore: " + plGiocatore + "\nnumero di pozioni disponibili: "
                    + numPozioni + "\npunti vita del mostro: " + plMostro
                    + "\nregole: verranno date delle opzioni inserire il nome dell'opzione che si sceglie");

            int round = 1;
            String s;

            boolean finito = false;

            while (!finito) {

                output.writeUTF("round: " + round + "\nopzioni: \n1.Combattere\n2.Pozione\n3.Esci");

                s = input.readUTF();

                if (s.equals("Combattere")) {

                    plGiocatore -= rnd.nextInt(plGiocatore) + 1;
                    plMostro -= rnd.nextInt(plMostro) + 1;

                    if (plGiocatore <= 0 && plMostro <= 0) {
                        output.writeUTF("Pareggio");
                        finito = true;
                    }

                    else if (plMostro <= 0) {
                        output.writeUTF("hai vinto");
                        finito = true;
                    }

                    else if (plGiocatore <= 0) {
                        output.writeUTF("hai perso");
                        finito = true;
                    }

                    else {
                        output.writeUTF("punti vita del giocatore: " + plGiocatore + "\n punti vita del mostro: " + plMostro);
                    }

                }

                else if (s.equals("Pozione")) {

                    if (numPozioni > 0) {
                        plGiocatore += rnd.nextInt(25);
                        numPozioni--;

                        output.writeUTF("punti vita del giocatore: " + plGiocatore + "\npunti vita del mostro: " + plMostro);
                    }

                    else {
                        output.writeUTF("pozioni finite\npunti vita del giocatore: " + plGiocatore + "\n punti vita del mostro: " + plMostro);
                    }
                }

                else if (s.equals("Esci")) {
                    finito = true;

                    output.writeUTF("partita persa");
                }

                else {
                    output.writeUTF("input non valido");
                    round--;
                }

                round++;

            }

            output.writeUTF("terminato");

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
