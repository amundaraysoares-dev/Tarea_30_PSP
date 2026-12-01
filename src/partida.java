import javax.print.DocFlavor;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Locale;
import java.util.Random;

public class partida extends Thread {
   Socket cliente;
   Comprobador comp;

    public  partida(  Socket cliente, Comprobador comp){
        this.cliente =cliente;
        this.comp = comp;

    }


    @Override
    public void run(){
        try {
            BufferedReader paquete = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
            PrintWriter mensage = new PrintWriter(cliente.getOutputStream(), true);

            Random aleatorio = new Random();
            int secreto = aleatorio.nextInt(0,100);
            int intentos = 0;
            String nombre = null;

            while (true){
                String jugador = paquete.readLine();

                if(jugador == null){
                    break;
                }else if (nombre == null){
                    String datos[] = jugador.trim().split("\\s+");
                    String saludo = datos[0];
                    if(saludo.toUpperCase().equals("HOLA")){
                        nombre = datos[1];
                        if (!nombre.isEmpty()){
                            mensage.println("jugador: "+ nombre);

                        }else {
                            mensage.println("ERR Identifícate con HOLA");
                        }




                    }else {
                        mensage.println("ERR Identifícate con HOLA");
                    }
                    continue;

                }

                if (jugador.trim().equalsIgnoreCase("ADIOS")){
                    mensage.println("OK Hasta luego");
                    break;

                }else if (jugador.trim().equalsIgnoreCase("RECORD")) {
                    mensage.println(comp.getRecord());
                    continue;
                }


                int numero;
                try {
                    numero = Integer.parseInt(jugador.trim());



                } catch (NumberFormatException  e) {
                    mensage.println("ERR Comando no válido");
                    continue;
                }
                intentos++;

                if(numero < secreto ){
                    String mayor ="MAYOR";
                    mensage.println(mayor);
                } else if (numero > secreto) {
                    String menor ="MENOR";
                    mensage.println(menor);
                }else if(numero == secreto){
                    String fin ="ACIERTO en " + intentos+ " intentos";
                    mensage.println(fin);
                    comp.record(nombre,intentos);
                    secreto = aleatorio.nextInt(0, 100);

                    intentos = 0;
                }

            }

            paquete.close();
            mensage.close();
            cliente.close();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
