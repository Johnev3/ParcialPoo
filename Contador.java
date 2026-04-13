package hilos.practica;

import hilos.ejercicio4.VentanaCargas;

import java.awt.*;

public class Contador implements Runnable{
    private int segundos = 0;
    private int minutos = 0;
    private VentanaCarga ventana;
    public boolean activo;

    public VentanaCarga getVentana() {
        return ventana;
    }

    public void setVentana(VentanaCarga ventana) {
        this.ventana = ventana;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getSegundos() {
        return segundos;
    }

    public void setSegundos(int segundos) {
        this.segundos = segundos;
    }

    public int getMinutos() {
        return minutos;
    }

    public void setMinutos(int minutos) {
        this.minutos = minutos;
    }

    public Contador(VentanaCarga ventana,boolean activo){
        this.ventana = ventana;
        this.activo = activo;
    }

    public void actualizar(Graphics g){
        g.setColor(Color.black);
        g.drawString(String.valueOf(getMinutos()) +":"+String.valueOf(getSegundos()),50,120);
    }
    @Override
    public void run() {
        while (activo){
            ventana.repaint();
            if(segundos==60){
                segundos = 0;
                minutos++;
            }else{
                segundos++;
            }
            try {
                Thread.sleep(1000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        Thread.currentThread().stop();
    }
}
