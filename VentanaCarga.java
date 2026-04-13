package hilos.practica;

import javax.swing.*;
import java.awt.*;

public class VentanaCarga extends JPanel {
    private int ybarra1;
    private int ybarra2;
    private BarraCarga barra1;
    private BarraCarga barra2;
    private Contador contador;
    public VentanaCarga(int ybarra1, int ybarra2,JFrame ventana) {
        this.ybarra1 = ybarra1;
        this.ybarra2 = ybarra2;

        barra1 = new BarraCarga(ybarra1,this,ventana.getWidth());
        barra2 = new BarraCarga(ybarra2,this,ventana.getWidth());
        contador = new Contador(this, barra1.isActivo());
        new Thread(barra1).start();
        new Thread(barra2).start();
        new Thread(contador).start();
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.fillRect(40,ybarra1-10,this.getWidth()-80,60);
        g.setColor(Color.green);
        g.fillRect(50,ybarra1,barra1.getPorcentaje(),40);
        g.setColor(Color.black);
        g.setFont(new Font("Arial",1,30));
        g.drawString(String.valueOf((barra1.getPorcentaje()*100)/(barra1.getWidth()-110)),50,25);
        contador.setActivo(true);
        contador.actualizar(g);
    }

    public static void main(String[] args) {
        JFrame ventana = new JFrame();
        ventana.setTitle("Ventana de carga");
        ventana.setSize(500,400);
        ventana.add(new VentanaCarga(40,120,ventana));
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setVisible(true);
    }
}


