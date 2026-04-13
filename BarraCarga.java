package hilos.practica;

import javax.swing.*;

public class BarraCarga implements Runnable{
    private int posX = 50;
    private int posY;
    private int width;
    private int porcentaje = 0;
    private JPanel ventana;
    private boolean activo = true;

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getPosX() {
        return posX;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public int getPosY() {
        return posY;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public int getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(int porcentaje) {
        this.porcentaje = porcentaje;
    }

    public JPanel getVentana() {
        return ventana;
    }

    public void setVentana(JPanel ventana) {
        this.ventana = ventana;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public BarraCarga(int posY, JPanel ventana, int width){
        this.posY = posY;
        this.ventana = ventana;
        this.width = width;
    }
    @Override
    public void run() {
        while(porcentaje < width - 110){
            System.out.println(ventana.getWidth());
            System.out.println(porcentaje);
            porcentaje++;
            ventana.repaint();
            try {
                Thread.sleep((int)(Math.random()*100));
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        activo = false;
    }
}
