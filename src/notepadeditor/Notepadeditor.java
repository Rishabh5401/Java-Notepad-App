package notepadeditor;

import java.io.FileInputStream;

public class Notepadeditor {
	public static void main(String[] args) {
//		new Notepad();
		try(FileInputStream fis=new FileInputStream("/home/rishabh-sharma/Documents/java/loops.java")){
		int i;
		while((i=fis.read()) !=-1) {
		System.out.print((char)i);
		}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
