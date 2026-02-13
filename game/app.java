package game;

import graphics.principalScreen;

public class app {
	
	protected principalScreen screen;
	
	public app() {
		screen = new principalScreen();
	}
	public static void main(String[] args) {
		new app();
	}
}