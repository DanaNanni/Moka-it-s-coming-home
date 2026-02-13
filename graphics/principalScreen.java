package graphics;

import javax.swing.*;

import graphics.panel.gamePanel;

import java.awt.*;

public class principalScreen extends JFrame {

    protected fullScreen screenSize;
    protected CardLayout cardLayout;
    protected gamePanel principalPanel;
	protected Image image;
    
	public principalScreen() {
		fullScreen screenSize = new fullScreen();
		setTitle("Moka it's coming home");
		setSize(screenSize.getwidth(), screenSize.getheigth());
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        principalPanel = new gamePanel();
		principalPanel.setLayout(cardLayout);

		add(principalPanel, BorderLayout.CENTER);

        setLocationRelativeTo(null);
		setResizable(false);
        setUndecorated(true);
        setVisible(true);
	}
} 
        
     
    
    
