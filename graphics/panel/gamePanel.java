package panel;

import javax.swing.*;
import java.awt.*;

public class gamePanel extends JPanel{

    protected Image image;
    
    public gamePanel() {
        JPanel panel = new JPanel();
        image = new ImageIcon(getClass().getResource("/image/background/Märchenland_Країна казок_ Image.gif")).getImage();
		panel.setBackground(new Color(0, 0, 0, 0));
        panel.add(new JLabel());
    }

    public void PanelConImagen() {
        image = new ImageIcon(getClass().getResource("/image/background/Märchenland_Країна казок_ Image.gif")).getImage();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Dibujar la imagen escalada al tamaño del panel
        g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        //repaint();
    }
}
