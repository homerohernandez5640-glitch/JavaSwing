import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class labelSwing extends JLabel{
    ImageIcon image = new ImageIcon("Patito.jpg");


    labelSwing(){
this.setText("Hello patito");
this.setIcon(image);
this.setHorizontalTextPosition(labelSwing.CENTER);
    this.setVerticalTextPosition(labelSwing.TOP);
}
}