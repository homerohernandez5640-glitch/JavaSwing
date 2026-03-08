import javax.swing.JFrame;
import javax.swing.ImageIcon;
import java.awt.Color;

public class ChildSwing extends JFrame{

ChildSwing(){

    this.setTitle("PatitoGame");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setResizable(true);
    this.setSize(500,500);

    this.setVisible(true);

    ImageIcon image = new ImageIcon("Patito.jpg");
    this.setIconImage(image.getImage());
    this.getContentPane().setBackground(new Color(255,0,255));

}

}