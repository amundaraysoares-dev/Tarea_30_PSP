public class Comprobador {
    int num=0;
    String nom;



    public synchronized void record(String nombre,int puntuacion) {
        if (num == 0 || num > puntuacion){
            num = puntuacion;
            nom = nombre;
            System.out.println("el jugador: "+nom +" Intentos: "+ num+ " tiene el record mas alto");
        }
    }
    public synchronized String getRecord(){
        if (num ==0){
            return ("OK Todavía no hay récord");

        }else {
            return ("OK Récord: "+num+ " intentos "+ " ("+ nom+")");
        }

    }







}
