package project;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JColorChooser;

public class FormatMenu {
	public static void bold() {
    Font currentfont=Frame.textArea.getFont();
    Font boldfont=currentfont.deriveFont(Font.BOLD);
    Frame.textArea.setFont(boldfont);
	}
	public static void italic() {
		Font currentfont=Frame.textArea.getFont();
		Font italicfont=currentfont.deriveFont(Font.ITALIC);
		Frame.textArea.setFont(italicfont);
	}
	public static void fontcolor() {
		Color selectedColor=JColorChooser.showDialog(null,"Selected Color",Color.BLACK); 
		if(selectedColor !=null) {
			Frame.textArea.setForeground(selectedColor);
		}
	}
	
}
