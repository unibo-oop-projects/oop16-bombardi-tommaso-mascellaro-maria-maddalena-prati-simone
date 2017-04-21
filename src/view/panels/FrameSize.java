package view.panels;

import java.awt.Toolkit;

public enum FrameSize {
	
	WIDTH,
	HEIGHT;
	
	public int getValue() {
		switch(this) {
			case WIDTH:		return Toolkit.getDefaultToolkit().getScreenSize().width/2;
			default: 		return (Toolkit.getDefaultToolkit().getScreenSize().height*2)/3;
		}
	}

	public String toString() {
		return this.toString();
	}

}
