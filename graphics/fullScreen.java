package graphics;

import java.awt.Dimension;
import java.awt.Toolkit;

public class fullScreen {
	
	int width, heigth;
	
	public fullScreen() {
		Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension size = toolkit.getScreenSize();
        heigth = size.height;
        width = size.width;
	}
	
	public int getheigth() {
		return heigth;
	}
	
	public int getwidth() {
		return width;
	}

}