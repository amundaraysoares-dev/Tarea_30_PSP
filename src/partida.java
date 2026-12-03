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
            PrintWriter mensaje = new PrintWriter(cliente.getOutputStream(), true);

            Random aleatorio = new Random();
            int secreto = aleatorio.nextInt(100)+1;
            int intentos = 0;
            String nombre = null;

            while (true){
                String jugador = paquete.readLine();

                if(jugador == null){
                    break;
                }else if (nombre == null){
                    String datos[] = jugador.trim().split("\\s+");
                    String saludo = datos[0];
                    if(saludo.toUpperCase().equals("HOLA") && datos.length > 1 && !datos[1].isEmpty()){
                        nombre = datos[1];
                        if (!nombre.isEmpty()){
                            mensaje.println("OK Hola, "+ nombre);

                        }else {
                            mensaje.println("ERR Identifícate con HOLA");
                        }




                    }else {
                        mensaje.println("ERR Identifícate con HOLA");
                    }
                    continue;

                }

                if (jugador.trim().equalsIgnoreCase("ADIOS")){
                    mensaje.println("OK Hasta luego");
                    break;

                }else if (jugador.trim().equalsIgnoreCase("RECORD")) {
                    mensaje.println(comp.getRecord());
                    continue;
                }


                int numero;
                try {
                    numero = Integer.parseInt(jugador.trim());



                } catch (NumberFormatException  e) {
                    mensaje.println("ERR Comando no válido");
                    continue;
                }
                intentos++;

                if(numero < secreto ){
                    String mayor ="MAYOR";
                    mensaje.println(mayor);
                } else if (numero > secreto) {
                    String menor ="MENOR";
                    mensaje.println(menor);
                }else if(numero == secreto){
                    String fin ="ACIERTO en " + intentos+ " intentos";
                    mensaje.println(fin);
                    comp.record(nombre,intentos);

                }

            }


            paquete.close();
            mensaje.close();
            cliente.close();


        } catch (Exception e) {
            System.out.println(" jugador desconectado");
            try {
                cliente.close();
            } catch (Exception ex) {}

        }

    }
}
