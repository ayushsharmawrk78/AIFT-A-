package Lec43;

import java.io.File;
import java.io.FileWriter;

public class Filewriting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		File f = new File( "/Users/ayushsharma/Desktop/untitled folder/demo3.txt");
	System.out.println(f.exists());
	
	try {
		
		FileWriter fr = new FileWriter(f);
		FileWriter fw = new FileWriter(f);
		
		System.out.println(f.canWrite());
		fr.write(" 1223333 ");
		fr.append("new data");
		fw.close();
		fr.close()
;//		
//	fr.write("hello world 2 3 4 4 4 4");
//		
//		
//		fr.write(" world 2");
//		
////	fw.write("new file writer");
////	fw.close();
//		fr.flush()
//	fr.close();
	} catch (Exception e) {
		// TODO: handle exception
	}
	
	}

}
