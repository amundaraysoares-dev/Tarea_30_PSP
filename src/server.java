
import java.net.ServerSocket;
import java.net.Socket;

public class server {


    public static  void main(String[] args){
        try{ServerSocket server =new ServerSocket(5555);
            Comprobador comp = new Comprobador();


            while (true) {

                Socket cliente = server.accept();
                partida jugador = new partida(cliente,comp);
                jugador.start();


            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }














}
