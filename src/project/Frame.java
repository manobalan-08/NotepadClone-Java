package project;
import java.awt.Image;
import java.awt.event.KeyEvent;

import javax.swing.*;
public class Frame {
            public static JFrame frame;
            public static JTextArea textArea;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
     createFrame();  // function to create the frame and setting a default close method is given
     createTextArea();//This function allows Us to add the text in the area set and scrollbar is added
     createMenuBar();//Menu bar such as file,edit,format,open,edit,save as is added.
     frame.setVisible(true);
	}
public static void createFrame() {
	frame=new JFrame("Agro Nanba");
	frame.setSize(500,400);
	ImageIcon icon=new ImageIcon("C:/Users/rampr/Downloads/Agro-Nanba-Logo.jfif");
	
	int width=64;
	int height=64;
	
	Image scaledImage=icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
	ImageIcon scaledIcon=new ImageIcon(scaledImage);
	frame.setIconImage(scaledIcon.getImage());
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}

public static void createTextArea() {
	textArea=new JTextArea();
	frame.add(textArea);
	JScrollPane Scrollbar=new JScrollPane(textArea);
	Scrollbar.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
	Scrollbar.setBorder(BorderFactory.createEmptyBorder());
	frame.add(Scrollbar);
}
public static void createMenuBar() {
	JMenuBar menu =new JMenuBar();
	frame.setJMenuBar(menu);
	
	JMenu filemenu= new JMenu("File");
	menu.add(filemenu);
	JMenu editmenu=new JMenu("Edit");
	menu.add(editmenu);
	JMenu format= new JMenu("Format Menu");
	menu.add(format);
	//Creating the file menu item
	JMenuItem New= new JMenuItem("New");
	
	New.addActionListener(e ->FileMenu.newfile());
	filemenu.add(New);
	New.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N,KeyEvent.CTRL_DOWN_MASK));
	JMenuItem open=new JMenuItem("Open");
	open.addActionListener(e ->FileMenu.openFile());
	filemenu.add(open);
	open.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O,KeyEvent.CTRL_DOWN_MASK));
	JMenuItem save=new JMenuItem("Save");
	
	save.addActionListener(e->FileMenu.SaveAs());
	filemenu.add(save);
	save.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S,KeyEvent.CTRL_DOWN_MASK));
	JMenuItem saveas=new JMenuItem("Save As");
	saveas.addActionListener(e->FileMenu.SaveAs());
	filemenu.add(saveas);
	saveas.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S,KeyEvent.CTRL_DOWN_MASK|KeyEvent.SHIFT_DOWN_MASK));
	
	//creating edit menu
	JMenuItem cutItem=new JMenuItem("Cut");
	cutItem.addActionListener(e->Edit.cut());
	editmenu.add(cutItem);
	cutItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X,KeyEvent.CTRL_DOWN_MASK));
	
	JMenuItem copyItem=new JMenuItem("Copy");
	copyItem.addActionListener(e->Edit.copy());
	editmenu.add(copyItem);
	copyItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C,KeyEvent.CTRL_DOWN_MASK));
	
	JMenuItem pasteItem=new JMenuItem("Paste");
	pasteItem.addActionListener(e->Edit.paste());
	editmenu.add(pasteItem);
	pasteItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_V,KeyEvent.CTRL_DOWN_MASK));
	
	JMenuItem selectItem=new JMenuItem("Select All");
	selectItem.addActionListener(e->Edit.selectAll());
	editmenu.add(selectItem);
	selectItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A,KeyEvent.CTRL_DOWN_MASK));
	
	//Creating Format Menu items
	
	JMenuItem boldItem=new JMenuItem("Bold");
	boldItem.addActionListener(e->FormatMenu.bold());
	editmenu.add(boldItem);
	
	JMenuItem italicItem=new JMenuItem("Italic");
	italicItem.addActionListener(e->FormatMenu.italic());
	editmenu.add(italicItem);
	
	JMenuItem fontcolorItem=new JMenuItem("Font Color");
	fontcolorItem.addActionListener(e->FormatMenu.fontcolor());
	editmenu.add(fontcolorItem);
	
}
}
   