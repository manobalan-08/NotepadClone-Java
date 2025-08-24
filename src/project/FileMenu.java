package project;

import java.awt.FileDialog;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JFrame;

public class FileMenu {
	public static JFrame frame;
	public static String filename;
	public static String filepath;
	public static String Directory;
 public static void newfile() {
	 Frame.textArea.setText(" ");
	 Frame.frame.setTitle("New");
 }
public static void openFile() {
	FileDialog filedialog=new FileDialog(frame,"Open File",FileDialog.LOAD);
	filedialog.setVisible(true);
	if(filedialog.getFile()!=null) {
		Directory=filedialog.getDirectory();
		filename=filedialog.getFile();
		filepath=Directory+filename;
		 Frame.frame.setTitle(filename);
		 try(BufferedReader reader=new BufferedReader(new FileReader(filepath)))
				 {
					 String Line;
					 Frame.textArea.setText(" ");
					 while((Line= reader.readLine())!=null) {
						 Frame.textArea.append(Line +"\n");
					 }
				 }
		 catch(IOException e) {
			 System.out.println("File Not Opened");
		 }
	}
}
public static void SaveAs() {
	FileDialog filedialog=new FileDialog(frame,"Save As",FileDialog.SAVE);
	filedialog.setVisible(true);
	if(filedialog.getFile()!=null) {
		Directory=filedialog.getDirectory();
		filename=filedialog.getFile();
		filepath=Directory+filename;
		Frame.frame.setTitle(filename);
		try{
			FileWriter writer=new FileWriter(filepath);
			writer.write(Frame.textArea.getText());
			writer.close();
		}
		catch(IOException e) {
			System.out.println("The File cannot be opened");
		}
	}
}
public static void Save() {
	if(filename==null) {
		SaveAs();
	}
	else {
		try{
			FileWriter writer=new FileWriter(filepath);
			writer.write(Frame.textArea.getText());
			writer.close();
		}
		catch(IOException e) {
			System.out.println("The File cannot be opened");
		}
	}
}
}
